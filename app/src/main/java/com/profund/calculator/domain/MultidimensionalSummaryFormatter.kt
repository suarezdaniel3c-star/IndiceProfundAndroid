package com.profund.calculator.domain

object MultidimensionalSummaryFormatter {

    fun formatFullClinicalSummary(
        profundResult: ProfundResult,
        scaleSummaries: List<ScaleStatusSummary>
    ): String {
        val sb = StringBuilder()
        sb.appendLine("HIPP — VALORACIÓN MULTIDIMENSIONAL DEL PACIENTE PLURIPATOLÓGICO (Anónimo)")
        sb.appendLine("Momento / ámbito: ${profundResult.setting.fullLabel}")
        sb.appendLine()
        sb.appendLine(ProfundCalculator.formatAnonymousClinicalSummary(profundResult))

        if (scaleSummaries.isNotEmpty()) {
            sb.appendLine()
            sb.appendLine("ESCALAS COMPLEMENTARIAS EVALUADAS:")
            scaleSummaries.forEach { summary ->
                val alertTag = if (summary.isAlert) " [ALERTA]" else ""
                sb.appendLine("- ${summary.scaleId.title}: ${summary.scoreText} — ${summary.interpretation}$alertTag")
            }
        }

        val activeAlerts = buildList {
            if (profundResult.isHighRiskAlert) {
                add("PROFUND ${profundResult.totalScore}/30 (≥ 7 pts)")
            }
            scaleSummaries.filter { it.isAlert }.forEach {
                add("${it.scaleId.title}: ${it.scoreText}")
            }
        }

        if (activeAlerts.isNotEmpty()) {
            sb.appendLine()
            sb.appendLine("ALERTAS CLÍNICAS ACTIVAS:")
            activeAlerts.forEach { sb.appendLine("  ! $it") }
        }

        return sb.toString().trim()
    }
}
