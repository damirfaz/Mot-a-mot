package com.example.reader

data class Story(val lang: String, val level: String, val title: String, val text: String)

private fun fr(level: String, title: String, text: String) = Story("fr", level, title, text)
private fun ru(level: String, title: String, text: String) = Story("ru", level, title, text)

val stories = listOf(
    fr("A1", "Le matin", "Marie se lève tôt. Elle ouvre la fenêtre et regarde le jardin. Le chat dort encore. Marie prépare un café et mange une tartine."),
    fr("A1", "Ma famille", "Je m'appelle Léo. J'ai une sœur et un frère. Mon père est cuisinier. Ma mère travaille à l'école. Le soir, nous mangeons ensemble."),
    fr("A1", "Au marché", "Le samedi, Paul va au marché. Il achète des pommes, du pain et du fromage. La vendeuse est très gentille. Il rentre à pied."),
    fr("A2", "Un voyage en train", "Hier, Julie a pris le train pour Lyon. Elle a trouvé une place près de la fenêtre. Pendant le trajet, elle a lu un roman et elle a parlé avec sa voisine."),
    fr("A2", "La panne", "Ce matin, mon vélo ne marchait plus. J'ai dû aller au travail en bus. Comme il y avait beaucoup de circulation, je suis arrivé en retard."),
    fr("A2", "Un anniversaire", "Pour les trente ans de Nina, ses amis ont organisé une fête surprise. Ils ont décoré le salon et préparé un gâteau au chocolat. Nina était très émue."),
    fr("B1", "Changer de métier", "Après dix ans dans une banque, Marc a décidé de devenir boulanger. Au début, sa famille s'inquiétait. Aujourd'hui, il se lève à quatre heures, mais il dit qu'il n'a jamais été aussi heureux."),
    fr("B1", "La ville sans voitures", "Dans certains quartiers, la mairie voudrait interdire les voitures le dimanche. Les habitants apprécient le calme, tandis que quelques commerçants craignent de perdre des clients."),
    fr("B1", "La lettre", "En rangeant le grenier, Claire a découvert une vieille lettre que sa grand-mère n'avait jamais envoyée. Si elle l'avait postée, l'histoire de la famille aurait peut-être été différente."),
    ru("A1", "Утро", "Анна встаёт рано. Она открывает окно и смотрит в сад. Кот ещё спит. Анна варит кофе и ест бутерброд."),
    ru("A1", "Моя семья", "Меня зовут Лев. У меня есть сестра и брат. Мой папа повар. Моя мама работает в школе. Вечером мы ужинаем вместе."),
    ru("A1", "На рынке", "В субботу Павел идёт на рынок. Он покупает яблоки, хлеб и сыр. Продавщица очень добрая. Домой он идёт пешком."),
    ru("A2", "Поездка на поезде", "Вчера Юля поехала на поезде в Казань. Она нашла место у окна. В дороге она читала роман и разговаривала с соседкой."),
    ru("A2", "Поломка", "Сегодня утром мой велосипед сломался. Мне пришлось ехать на работу на автобусе. На дорогах были пробки, и я опоздал."),
    ru("A2", "День рождения", "На тридцатилетие Нины друзья устроили сюрприз. Они украсили комнату и испекли шоколадный торт. Нина была очень тронута."),
    ru("B1", "Новая профессия", "Проработав десять лет в банке, Марк решил стать пекарем. Сначала семья волновалась. Теперь он встаёт в четыре утра, но говорит, что никогда не был так счастлив."),
    ru("B1", "Город без машин", "В некоторых районах власти хотят запретить машины по воскресеньям. Жителям нравится тишина, а некоторые продавцы боятся потерять покупателей."),
    ru("B1", "Письмо", "Разбирая чердак, Клара нашла старое письмо, которое её бабушка так и не отправила. Если бы она его послала, история семьи могла бы сложиться иначе."),
    fr("A1","Mon chien","J'ai un petit chien noir. Il s'appelle Max. Il aime courir dans le parc. La nuit, il dort près de mon lit."),
    fr("A1","Le temps","Aujourd'hui, il pleut. Je prends mon parapluie et mes bottes. Demain, il va faire beau."),
    fr("A2","Chez le médecin","Depuis deux jours, Hugo avait mal à la gorge. Le médecin l'a examiné et lui a conseillé de se reposer."),
    fr("A2","Le déménagement","Nous avons déménagé le mois dernier. Le nouvel appartement est plus petit, mais il est beaucoup plus lumineux."),
    fr("B1","Apprendre une langue","Quand j'ai commencé le français, je n'osais pas parler. Petit à petit, j'ai compris que les erreurs faisaient partie du chemin."),
    fr("B1","Le télétravail","Travailler chez soi permet de gagner du temps. Pourtant, beaucoup de gens regrettent les discussions avec leurs collègues."),
    ru("A1","Моя собака","У меня есть маленький чёрный пёс. Его зовут Макс. Он любит бегать в парке. Ночью он спит у моей кровати."),
    ru("A1","Погода","Сегодня идёт дождь. Я беру зонт и сапоги. Завтра будет хорошая погода."),
    ru("A2","У врача","Уже два дня у Игоря болело горло. Врач осмотрел его и посоветовал отдохнуть."),
    ru("A2","Переезд","В прошлом месяце мы переехали. Новая квартира меньше, но в ней гораздо светлее."),
    ru("B1","Изучение языка","Когда я начал учить русский, я боялся говорить. Постепенно я понял, что ошибки являются частью пути."),
    ru("B1","Удалённая работа","Работая дома, можно экономить время. Однако многим не хватает разговоров с коллегами.")
)
