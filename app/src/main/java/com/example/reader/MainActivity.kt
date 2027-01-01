package com.example.reader

import android.os.Bundle
import android.speech.tts.TextToSpeech
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.mlkit.nl.translate.Translation
import com.google.mlkit.nl.translate.TranslatorOptions
import java.util.Locale

class MainActivity : ComponentActivity() {
    private var tts: TextToSpeech? = null
    private fun translator(from: String, to: String) = Translation.getClient(
        TranslatorOptions.Builder().setSourceLanguage(from).setTargetLanguage(to).build()
    )
    private val frRu by lazy { translator("fr", "ru") }
    private val ruFr by lazy { translator("ru", "fr") }

    private fun speak(text: String, lang: String) {
        tts?.language = Locale(lang)
        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "id")
    }

    private fun translate(word: String, lang: String, done: (String?) -> Unit) {
        val t = if (lang == "fr") frRu else ruFr
        t.downloadModelIfNeeded()
            .onSuccessTask { t.translate(word) }
            .addOnSuccessListener { done(it) }
            .addOnFailureListener { done(null) }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        tts = TextToSpeech(this) {}
        setContent { MaterialTheme { Surface(Modifier.fillMaxSize()) { App() } } }
    }

    override fun onDestroy() {
        tts?.shutdown()
        frRu.close()
        ruFr.close()
        super.onDestroy()
    }

    @OptIn(ExperimentalLayoutApi::class)
    @Composable
    fun App() {
        val prefs = remember { getSharedPreferences("words", MODE_PRIVATE) }
        var lang by remember { mutableStateOf("fr") }
        var level by remember { mutableStateOf("A1") }
        var story by remember { mutableStateOf<Story?>(null) }
        var full by remember { mutableStateOf("") }
        var slow by remember { mutableStateOf(false) }
        var cards by remember { mutableStateOf(listOf<String>()) }
        var open by remember { mutableStateOf(false) }
        val done = remember { getSharedPreferences("done", MODE_PRIVATE) }
        var read by remember { mutableStateOf(done.all.keys.toSet()) }
        LaunchedEffect(slow) { tts?.setSpeechRate(if (slow) 0.6f else 1f) }
        var showWords by remember { mutableStateOf(false) }
        var word by remember { mutableStateOf("") }
        var result by remember { mutableStateOf("") }
        var saved by remember { mutableStateOf(prefs.all.mapValues { it.value.toString() }) }
        LaunchedEffect(story) { full = ""; word = "" }
        BackHandler(story != null || showWords || cards.isNotEmpty()) { story = null; showWords = false; word = ""; cards = listOf() }

        Column(
            Modifier.safeDrawingPadding().verticalScroll(rememberScrollState()).padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            val current = story
            if (cards.isNotEmpty()) {
                val key = cards.first()
                Text("Осталось: ${cards.size}")
                Text(key.substringAfter(':'), fontSize = 32.sp)
                Button({ speak(key.substringAfter(':'), key.substringBefore(':')) }) { Text("Слушать") }
                if (open) {
                    Text(saved[key] ?: "", fontSize = 26.sp)
                    Button({ cards = cards.drop(1); open = false }) { Text("Помню") }
                    OutlinedButton({ cards = cards.drop(1) + key; open = false }) { Text("Повторить ещё") }
                } else Button({ open = true }) { Text("Показать перевод") }
            } else if (showWords) {
                Text("Мои слова: ${saved.size}", fontSize = 24.sp)
                if (saved.isEmpty()) Text("Откройте текст, нажмите на слово и сохраните его.")
                Button({ cards = saved.keys.shuffled(); open = false }, enabled = saved.isNotEmpty()) { Text("Повторить карточки") }
                saved.toSortedMap().forEach { (key, value) ->
                    Text("${key.substringAfter(':')} = $value", Modifier.clickable {
                        speak(key.substringAfter(':'), key.substringBefore(':'))
                    }, fontSize = 18.sp)
                    TextButton({ prefs.edit().remove(key).apply(); saved = saved - key }) { Text("Удалить") }
                }
            } else if (current == null) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(lang == "fr", { lang = "fr" }, { Text("Учу французский") })
                    FilterChip(lang == "ru", { lang = "ru" }, { Text("Учу русский") })
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("A1", "A2", "B1").forEach { l ->
                        FilterChip(level == l, { level = l }, { Text(l) })
                    }
                }
                stories.filter { it.lang == lang && it.level == level }.forEach {
                    Text(if (it.lang + it.title in read) "✓ " + it.title else it.title, Modifier.fillMaxWidth().clickable { story = it }.padding(vertical = 8.dp), fontSize = 22.sp)
                }
                Button({ showWords = true }) { Text("Мои слова") }
            } else {
                Text(current.title, fontSize = 26.sp)
                Button({ speak(current.text, current.lang) }) { Text("Слушать") }
                FilterChip(slow, { slow = !slow }, { Text("Медленно") })
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    current.text.split(" ").forEach { raw ->
                        Text(raw, Modifier.clickable {
                            val w = raw.trim { !it.isLetter() }.lowercase()
                            word = w
                            result = "Перевожу… (в первый раз загружается словарь)"
                            speak(w, current.lang)
                            translate(w, current.lang) {
                                if (word == w) result = it ?: "Не получилось. Проверьте интернет и нажмите ещё раз."
                            }
                        }.padding(vertical = 6.dp), fontSize = 20.sp)
                    }
                }
                OutlinedButton({
                    full = "Перевожу…"
                    translate(current.text, current.lang) { if (story == current) full = it ?: "Не получилось. Проверьте интернет." }
                }) { Text("Перевести весь текст") }
                if (full.isNotEmpty()) Text(full, fontSize = 18.sp)
                val id = current.lang + current.title
                Button({ done.edit().putBoolean(id, true).apply(); read = read + id }, enabled = id !in read) {
                    Text(if (id in read) "Прочитано" else "Отметить прочитанным")
                }
                if (word.isNotEmpty()) {
                    HorizontalDivider()
                    Text("$word: $result", fontSize = 20.sp)
                    val key = "${current.lang}:$word"
                    val ready = !result.startsWith("Перевожу") && !result.startsWith("Не получилось")
                    Button({
                        prefs.edit().putString(key, result).apply()
                        saved = saved + (key to result)
                    }, enabled = ready && key !in saved) { Text(if (key in saved) "Сохранено" else "Сохранить слово") }
                }
            }
        }
    }
}
