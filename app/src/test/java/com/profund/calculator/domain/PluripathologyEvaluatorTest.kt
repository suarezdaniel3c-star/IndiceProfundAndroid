package com.profund.calculator.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PluripathologyEvaluatorTest {

    @Test
    fun `cero o una categoria no cumplen criterio de pluripatologia`() {
        val none = PluripathologyEvaluator.evaluate(emptySet())
        val single = PluripathologyEvaluator.evaluate(setOf(PluripathologyCategory.CATEGORY_A))

        assertFalse(none.meetsCriteria)
        assertFalse(single.meetsCriteria)
        assertEquals(1, single.categoryCount)
    }

    @Test
    fun `dos o mas categorias distintas cumplen criterio y se ordenan alfabeticamente`() {
        val assessment = PluripathologyEvaluator.evaluate(
            setOf(
                PluripathologyCategory.CATEGORY_E,
                PluripathologyCategory.CATEGORY_A,
                PluripathologyCategory.CATEGORY_C
            )
        )

        assertTrue(assessment.meetsCriteria)
        assertEquals(3, assessment.categoryCount)
        assertEquals("A, C, E", assessment.formattedCodes)
    }

    @Test
    fun `resumen anonimo incluye resultado de pluripatologia cuando fue evaluado`() {
        val assessment = PluripathologyEvaluator.evaluate(
            setOf(PluripathologyCategory.CATEGORY_A, PluripathologyCategory.CATEGORY_B)
        )
        val result = ProfundCalculator.calculate(
            selectedCriteria = setOf(ProfundCriterion.DEMENTIA),
            setting = CareSetting.HOSPITAL_DISCHARGE,
            pluripathologyAssessment = assessment
        )

        val summary = ProfundCalculator.formatAnonymousClinicalSummary(result)
        assertTrue(summary.contains("Cumple (2 categorías: A, B)"))
    }
}
