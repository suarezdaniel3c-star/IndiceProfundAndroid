package com.profund.calculator.domain

// ---------------- Lawton & Brody (AIVD) ----------------

enum class ReferenceSex(val label: String, val alertCutoffExclusive: Int) {
    FEMALE("Mujer (8 actividades; alerta < 8)", 8),
    MALE("Varón (5 actividades habituales; alerta < 5)", 5)
}

enum class LawtonActivity(
    val title: String,
    val options: List<Pair<Int, String>>
) {
    TELEPHONE(
        "1. Uso del teléfono",
        listOf(
            1 to "Utiliza el teléfono por iniciativa propia / contesta",
            0 to "No es capaz de usar el teléfono"
        )
    ),
    SHOPPING(
        "2. Hacer compras",
        listOf(
            1 to "Realiza todas las compras necesarias independientemente",
            0 to "Necesita compañía o es incapaz de comprar"
        )
    ),
    FOOD_PREP(
        "3. Preparación de la comida",
        listOf(
            1 to "Organiza, prepara y sirve las comidas adecuadamente solo",
            0 to "Necesita que le preparen y sirvan la comida"
        )
    ),
    HOUSEKEEPING(
        "4. Cuidado de la casa",
        listOf(
            1 to "Mantiene la casa solo o con ayuda ocasional para tareas pesadas",
            0 to "Necesita ayuda en las tareas o no participa"
        )
    ),
    LAUNDRY(
        "5. Lavado de la ropa",
        listOf(
            1 to "Lava por sí solo toda su ropa o prendas pequeñas",
            0 to "Todo el lavado debe ser realizado por otro"
        )
    ),
    TRANSPORT(
        "6. Uso de medios de transporte",
        listOf(
            1 to "Viaja solo en transporte público, taxi o conduce su auto",
            0 to "Solo viaja acompañado o no realiza desplazamientos"
        )
    ),
    MEDICATION(
        "7. Responsabilidad respecto a la medicación",
        listOf(
            1 to "Toma la medicación a la hora y dosis correcta por sí solo",
            0 to "Necesita que le preparen la medicación o es incapaz"
        )
    ),
    FINANCES(
        "8. Manejo de asuntos económicos",
        listOf(
            1 to "Se encarga de sus asuntos económicos por sí solo (o compras diarias)",
            0 to "Incapaz de manejar dinero"
        )
    )
}

data class LawtonResult(
    val totalScore: Int,
    val referenceSex: ReferenceSex,
    val interpretation: String,
    val isAlert: Boolean
)

object LawtonBrodyCalculator {
    fun defaultIndependentSelection(): Map<LawtonActivity, Int> =
        LawtonActivity.entries.associateWith { 1 }

    fun calculate(selections: Map<LawtonActivity, Int>, sex: ReferenceSex): LawtonResult {
        val score = LawtonActivity.entries.sumOf { selections[it] ?: 0 }
        val isAlert = score < sex.alertCutoffExclusive
        val interpretation = when {
            score == 8 -> "Independencia total en AIVD"
            !isAlert -> "Independencia conservada para el punto de corte"
            score >= 4 -> "Dependencia instrumental moderada"
            score >= 1 -> "Dependencia instrumental severa"
            else -> "Dependencia instrumental total"
        }
        return LawtonResult(
            totalScore = score,
            referenceSex = sex,
            interpretation = interpretation,
            isAlert = isAlert
        )
    }
}

// ---------------- Índice PROFUNCTION (12-month functional decline >= 20 pts Barthel) ----------------

enum class ProfunctionCriterion(val title: String, val detail: String) {
    AGE_85_OR_OLDER("Edad ≥ 85 años", "1 punto"),
    CHRONIC_NEUROLOGICAL("Enfermedad neurológica crónica", "ACV/ictus o enfermedad neurológica con secuela motora o cognitiva (1 pt)."),
    CHRONIC_OSTEOARTICULAR("Enfermedad osteoarticular crónica", "Patología osteoarticular limitante (1 pt)."),
    SEVERE_DYSPNEA("Disnea NYHA III–IV y/o mMRC 3–4", "1 punto."),
    FOUR_OR_MORE_CATEGORIES("≥ 4 categorías de pluripatología (A–H)", "Carga pluripatológica extensa (1 pt)."),
    BARTHEL_UNDER_60("Índice de Barthel basal < 60 puntos", "Dependencia funcional basal moderada–total (1 pt)."),
    SOCIAL_RISK("Riesgo o problema social (Gijón ≥ 10 pts)", "Vulnerabilidad sociofamiliar (1 pt).")
}

enum class ProfunctionRiskLevel(
    val label: String,
    val declineProbability: String,
    val isAlert: Boolean
) {
    LOW("Riesgo bajo (0 pts)", "~21% – 24% de deterioro funcional a 12 meses", false),
    INTERMEDIATE("Riesgo intermedio (1–3 pts)", "~30% – 34% de deterioro funcional a 12 meses", false),
    HIGH("Riesgo alto (≥ 4 pts)", "~38% – 46% de deterioro funcional (caída ≥ 20 pts Barthel) a 12 meses", true)
}

data class ProfunctionResult(
    val totalScore: Int,
    val riskLevel: ProfunctionRiskLevel,
    val selectedCriteria: Set<ProfunctionCriterion>
)

object ProfunctionCalculator {
    const val MAX_SCORE = 7

    fun calculate(selected: Set<ProfunctionCriterion>): ProfunctionResult {
        val score = selected.size
        val risk = when {
            score == 0 -> ProfunctionRiskLevel.LOW
            score <= 3 -> ProfunctionRiskLevel.INTERMEDIATE
            else -> ProfunctionRiskLevel.HIGH
        }
        return ProfunctionResult(totalScore = score, riskLevel = risk, selectedCriteria = selected)
    }
}

// ---------------- Clinical Frailty Scale (CFS / Rockwood 1–9) ----------------

enum class ClinicalFrailtyLevel(
    val score: Int,
    val title: String,
    val description: String
) {
    VERY_FIT(1, "1. Muy en forma", "Robusto, activo, enérgico y motivado; hace ejercicio habitualmente."),
    WELL(2, "2. En forma / Bien", "Sin síntomas activos de enfermedad, menos activo que el nivel 1."),
    MANAGING_WELL(3, "3. Manejo adecuado", "Problemas médicos bien controlados, actividad física ocasional."),
    VULNERABLE(4, "4. Vulnerable / Fragilidad muy leve", "No depende de otros, pero los síntomas limitan sus actividades."),
    MILDLY_FRAIL(5, "5. Fragilidad leve", "Enlentecimiento evidente; necesita ayuda en AIVD complejas (finanzas, medicación)."),
    MODERATELY_FRAIL(6, "6. Fragilidad moderada", "Necesita ayuda en actividades fuera del hogar, tareas domésticas y baño/vestido."),
    SEVERELY_FRAIL(7, "7. Fragilidad severa", "Completamente dependiente para el cuidado personal (físico o cognitivo), estable."),
    VERY_SEVERELY_FRAIL(8, "8. Fragilidad muy severa", "Completamente dependiente y próximo al final de la vida."),
    TERMINALLY_ILL(9, "9. Enfermo terminal", "Expectativa de vida menor a 6 meses sin otra fragilidad evidente.")
}

data class ClinicalFrailtyResult(
    val level: ClinicalFrailtyLevel,
    val isAlert: Boolean
) {
    val interpretation: String
        get() = when (level.score) {
            in 1..3 -> "Robusto / Sin fragilidad"
            4 -> "Vulnerable (prefrágil)"
            5 -> "Fragilidad leve"
            6 -> "Fragilidad moderada"
            in 7..8 -> "Fragilidad severa–muy severa"
            else -> "Situación terminal"
        }
}

object ClinicalFrailtyCalculator {
    fun evaluate(level: ClinicalFrailtyLevel): ClinicalFrailtyResult =
        ClinicalFrailtyResult(level = level, isAlert = level.score >= 5)
}
