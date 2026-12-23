package com.profund.calculator.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ProfundCalculatorTest {

    @Test
    fun `puntaje 0 clasifica como riesgo bajo`() {
        val result = ProfundCalculator.calculate(emptySet(), CareSetting.HOSPITAL_DISCHARGE)
        assertEquals(0, result.totalScore)
        assertEquals(RiskLevel.LOW, result.riskLevel)
    }

    @Test
    fun `todos los criterios activos suman exactamente 30 puntos`() {
        val result = ProfundCalculator.calculate(
            selectedCriteria = ProfundCriterion.entries.toSet(),
            setting = CareSetting.HOSPITAL_DISCHARGE
        )
        assertEquals(ProfundCalculator.MAX_SCORE, result.totalScore)
        assertEquals(RiskLevel.HIGH, result.riskLevel)
    }

    @Test
    fun `cada criterio individual aporta su puntaje validado`() {
        val expectedPoints = mapOf(
            ProfundCriterion.AGE_85_OR_OLDER to 3,
            ProfundCriterion.ACTIVE_NEOPLASIA to 6,
            ProfundCriterion.DEMENTIA to 3,
            ProfundCriterion.SEVERE_DYSPNEA to 3,
            ProfundCriterion.DELIRIUM_LAST_ADMISSION to 3,
            ProfundCriterion.HEMOGLOBIN_UNDER_10 to 3,
            ProfundCriterion.BARTHEL_UNDER_60 to 4,
            ProfundCriterion.NO_CAREGIVER_OR_NON_SPOUSE to 2,
            ProfundCriterion.FOUR_OR_MORE_ADMISSIONS to 3
        )
        expectedPoints.forEach { (criterion, points) ->
            val result = ProfundCalculator.calculate(setOf(criterion), CareSetting.HOSPITAL_DISCHARGE)
            assertEquals("Puntaje incorrecto para ${criterion.name}", points, result.totalScore)
        }
    }

    @Test
    fun `puntos de corte entre estratos son exactos`() {
        assertEquals(RiskLevel.LOW, ProfundCalculator.riskLevelFor(0))
        assertEquals(RiskLevel.LOW, ProfundCalculator.riskLevelFor(2))
        assertEquals(RiskLevel.LOW_INTERMEDIATE, ProfundCalculator.riskLevelFor(3))
        assertEquals(RiskLevel.LOW_INTERMEDIATE, ProfundCalculator.riskLevelFor(6))
        assertEquals(RiskLevel.INTERMEDIATE_HIGH, ProfundCalculator.riskLevelFor(7))
        assertEquals(RiskLevel.INTERMEDIATE_HIGH, ProfundCalculator.riskLevelFor(10))
        assertEquals(RiskLevel.HIGH, ProfundCalculator.riskLevelFor(11))
        assertEquals(RiskLevel.HIGH, ProfundCalculator.riskLevelFor(30))
    }

    @Test
    fun `mortalidad estimada cambia segun el ambito asistencial`() {
        val criteria = setOf(ProfundCriterion.ACTIVE_NEOPLASIA, ProfundCriterion.DEMENTIA) // 9 pts
        val hospital = ProfundCalculator.calculate(criteria, CareSetting.HOSPITAL_DISCHARGE)
        val primary = ProfundCalculator.calculate(criteria, CareSetting.PRIMARY_CARE)

        assertEquals(RiskLevel.INTERMEDIATE_HIGH, hospital.riskLevel)
        assertEquals("45,0% – 50,0%", hospital.estimatedMortality)
        assertEquals("36% en el grupo de ≥ 7 pts", primary.estimatedMortality)
        assertEquals("16,7%", RiskLevel.LOW.primaryCareTwoYearMortality)
        assertEquals("19,5%", RiskLevel.LOW_INTERMEDIATE.primaryCareTwoYearMortality)
        assertEquals("36% en el grupo de ≥ 7 pts", RiskLevel.HIGH.primaryCareTwoYearMortality)
    }

    @Test
    fun `resumen anonimo incluye Barthel y nota de calibracion en Atencion Primaria`() {
        val result = ProfundCalculator.calculate(
            selectedCriteria = setOf(ProfundCriterion.BARTHEL_UNDER_60),
            setting = CareSetting.PRIMARY_CARE,
            computedBarthelScore = 50
        )

        val summary = ProfundCalculator.formatAnonymousClinicalSummary(result)
        assertTrue(summary.contains("4/30 puntos"))
        assertTrue(summary.contains("50/100 pts (Dependencia moderada)"))
        assertTrue(summary.contains("Atención Primaria"))
        assertTrue(summary.contains("sobreestimar la mortalidad observada"))
        assertFalse(summary.contains("DNI"))
        assertEquals("Sin cuidador o cuidador distinto al cónyuge", ProfundCriterion.NO_CAREGIVER_OR_NON_SPOUSE.title)
    }
}
