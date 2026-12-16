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
        assertEquals(30, result.totalScore)
        assertEquals(RiskLevel.HIGH, result.riskLevel)
    }

    @Test
    fun `puntos de corte entre estratos son exactos`() {
        val low = ProfundCalculator.calculate(
            setOf(ProfundCriterion.NO_CAREGIVER_OR_NON_SPOUSE),
            CareSetting.PRIMARY_CARE
        )
        assertEquals(RiskLevel.LOW, low.riskLevel)

        val lowMid = ProfundCalculator.calculate(
            setOf(ProfundCriterion.DEMENTIA),
            CareSetting.PRIMARY_CARE
        )
        assertEquals(RiskLevel.LOW_INTERMEDIATE, lowMid.riskLevel)

        val midHigh = ProfundCalculator.calculate(
            setOf(ProfundCriterion.BARTHEL_UNDER_60, ProfundCriterion.DEMENTIA),
            CareSetting.HOSPITAL_DISCHARGE
        )
        assertEquals(RiskLevel.INTERMEDIATE_HIGH, midHigh.riskLevel)

        val high = ProfundCalculator.calculate(
            setOf(
                ProfundCriterion.ACTIVE_NEOPLASIA,
                ProfundCriterion.DEMENTIA,
                ProfundCriterion.NO_CAREGIVER_OR_NON_SPOUSE
            ),
            CareSetting.HOSPITAL_DISCHARGE
        )
        assertEquals(RiskLevel.HIGH, high.riskLevel)
    }

    @Test
    fun `umbral de Barthel menor a 60 funciona correctamente`() {
        assertTrue(BarthelCalculator.meetsProfundThreshold(55))
        assertFalse(BarthelCalculator.meetsProfundThreshold(60))
    }
}
