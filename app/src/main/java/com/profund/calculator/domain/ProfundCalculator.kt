package com.profund.calculator.domain

object ProfundCalculator {

    fun calculate(
        selectedCriteria: Set<ProfundCriterion>,
        setting: CareSetting,
        computedBarthelScore: Int? = null,
        pluripathologyAssessment: PluripathologyAssessment? = null
    ): ProfundResult {
        val score = selectedCriteria.sumOf { it.points }
        val risk = when (score) {
            in 0..2 -> RiskLevel.LOW
            in 3..6 -> RiskLevel.LOW_INTERMEDIATE
            in 7..10 -> RiskLevel.INTERMEDIATE_HIGH
            else -> RiskLevel.HIGH
        }

        return ProfundResult(
            totalScore = score,
            riskLevel = risk,
            setting = setting,
            selectedCriteria = selectedCriteria,
            computedBarthelScore = computedBarthelScore,
            pluripathologyAssessment = pluripathologyAssessment
        )
    }

    fun formatAnonymousClinicalSummary(result: ProfundResult): String {
        val sb = StringBuilder()
        sb.appendLine("ÍNDICE PROFUND (Resumen clínico anónimo)")

        result.pluripathologyAssessment?.let { assessment ->
            val status = if (assessment.meetsCriteria) {
                "Cumple (${assessment.categoryCount} categorías: ${assessment.formattedCodes})"
            } else {
                val codesDetail = if (assessment.categoryCount == 0) {
                    "ninguna categoría marcada"
                } else {
                    "1 categoría: ${assessment.formattedCodes}"
                }
                "No cumple ($codesDetail; interpretar PROFUND con cautela)"
            }
            sb.appendLine("- Criterio de pluripatología (Ollero-Baturone A-H): $status")
        }

        sb.appendLine("- Puntaje total: ${result.totalScore}/30 puntos")
        sb.appendLine("- Estrato de riesgo: ${result.riskLevel.label}")
        sb.appendLine("- Ámbito evaluado: ${result.setting.shortLabel}")
        sb.appendLine("- ${result.setting.horizonLabel}: ${result.estimatedMortality}")

        if (result.computedBarthelScore != null) {
            sb.appendLine("- Índice de Barthel calculado: ${result.computedBarthelScore}/100 pts")
        }

        if (result.selectedCriteria.isEmpty()) {
            sb.appendLine("- Criterios positivos: Ninguno")
        } else {
            sb.appendLine("- Criterios positivos:")
            ProfundCriterion.entries
                .filter { it in result.selectedCriteria }
                .forEach { criterion ->
                    sb.appendLine("  * ${criterion.title} (+${criterion.points} pts)")
                }
        }

        sb.appendLine("Nota: Herramienta de apoyo pronóstico; interpretar según juicio clínico individualizado.")
        return sb.toString().trim()
    }
}
