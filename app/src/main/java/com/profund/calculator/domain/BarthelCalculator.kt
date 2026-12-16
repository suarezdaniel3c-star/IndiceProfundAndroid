package com.profund.calculator.domain

data class BarthelOption(
    val points: Int,
    val label: String
)

enum class BarthelActivity(
    val title: String,
    val options: List<BarthelOption>
) {
    FEEDING(
        title = "1. Comer",
        options = listOf(
            BarthelOption(10, "Independiente (capaz de usar cubiertos)"),
            BarthelOption(5, "Necesita ayuda (cortar, untar)"),
            BarthelOption(0, "Dependiente")
        )
    ),
    TRANSFERS(
        title = "2. Trasladarse silla / cama",
        options = listOf(
            BarthelOption(15, "Independiente"),
            BarthelOption(10, "Mínima ayuda física o supervisión"),
            BarthelOption(5, "Gran ayuda (capaz de sentarse)"),
            BarthelOption(0, "Dependiente (no mantiene sedestación)")
        )
    ),
    GROOMING(
        title = "3. Aseo personal",
        options = listOf(
            BarthelOption(5, "Independiente (lavarse cara, dientes, peinarse)"),
            BarthelOption(0, "Dependiente")
        )
    ),
    TOILET_USE(
        title = "4. Uso del retrete / baño",
        options = listOf(
            BarthelOption(10, "Independiente"),
            BarthelOption(5, "Necesita ayuda parcial"),
            BarthelOption(0, "Dependiente")
        )
    ),
    BATHING(
        title = "5. Bañarse o ducharse",
        options = listOf(
            BarthelOption(5, "Independiente"),
            BarthelOption(0, "Dependiente")
        )
    ),
    MOBILITY(
        title = "6. Desplazarse",
        options = listOf(
            BarthelOption(15, "Independiente (camina al menos 50 m)"),
            BarthelOption(10, "Camina con ayuda o supervisión"),
            BarthelOption(5, "Independiente en silla de ruedas"),
            BarthelOption(0, "Inmóvil")
        )
    ),
    STAIRS(
        title = "7. Subir y bajar escaleras",
        options = listOf(
            BarthelOption(10, "Independiente"),
            BarthelOption(5, "Necesita ayuda o supervisión"),
            BarthelOption(0, "Incapaz")
        )
    ),
    DRESSING(
        title = "8. Vestirse y desvestirse",
        options = listOf(
            BarthelOption(10, "Independiente"),
            BarthelOption(5, "Necesita ayuda (hace al menos la mitad)"),
            BarthelOption(0, "Dependiente")
        )
    ),
    BOWELS(
        title = "9. Control de heces",
        options = listOf(
            BarthelOption(10, "Continente"),
            BarthelOption(5, "Accidente ocasional"),
            BarthelOption(0, "Incontinente")
        )
    ),
    BLADDER(
        title = "10. Control de orina",
        options = listOf(
            BarthelOption(10, "Continente (o maneja sonda solo)"),
            BarthelOption(5, "Accidente ocasional"),
            BarthelOption(0, "Incontinente o sonda sin manejo propio")
        )
    )
}

object BarthelCalculator {

    fun defaultIndependentSelection(): Map<BarthelActivity, Int> =
        BarthelActivity.entries.associateWith { it.options.first().points }

    fun calculateScore(selections: Map<BarthelActivity, Int>): Int =
        BarthelActivity.entries.sumOf { activity ->
            selections[activity] ?: 0
        }

    fun dependencyCategory(score: Int): String = when {
        score == 100 -> "Independiente"
        score >= 60 -> "Dependencia leve"
        score >= 40 -> "Dependencia moderada"
        score >= 20 -> "Dependencia grave"
        else -> "Dependencia total"
    }

    fun meetsProfundThreshold(score: Int): Boolean = score < 60
}
