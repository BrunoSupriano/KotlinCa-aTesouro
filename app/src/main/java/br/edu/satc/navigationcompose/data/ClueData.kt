package br.edu.satc.navigationcompose.data

data class Clue(
    val riddle: String,
    val hint: String,
    val answer: String,
    val emoji: String
)

val clues = listOf(
    Clue(
        riddle = "Tenho cidades sem casas, florestas sem árvores e água sem peixes. O que sou?",
        hint = "Você me usa para se localizar no mundo",
        answer = "mapa",
        emoji = "🗺️"
    ),
    Clue(
        riddle = "Quanto mais me tiras, maior fico. O que sou?",
        hint = "Pense em algo que existe no chão",
        answer = "buraco",
        emoji = "🕳️"
    ),
    Clue(
        riddle = "Voo sem asas, choro sem olhos e não tenho boca, mas faço barulho. O que sou?",
        hint = "Olhe para o céu quando chove",
        answer = "nuvem",
        emoji = "☁️"
    ),
    Clue(
        riddle = "Tenho 12 filhos, cada um com cerca de 30 filhos. Você me consulta todos os dias. O que sou?",
        hint = "Fica na parede e marca os dias do ano",
        answer = "calendario",
        emoji = "📅"
    )
)
