package com.profund.calculator.ui

import com.profund.calculator.domain.BarthelActivity
import com.profund.calculator.domain.CareSetting
import com.profund.calculator.domain.PluripathologyCategory
import com.profund.calculator.domain.ProfundCriterion
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ProfundViewModelTest {

    @Test
    fun `aplicar Barthel menor a 60 marca el criterio y guarda el puntaje`() {
        val vm = ProfundViewModel()
        // Reducir 45 puntos para quedar en 55/100
        vm.updateBarthelActivity(BarthelActivity.TRANSFERS, 0)   // -15
        vm.updateBarthelActivity(BarthelActivity.MOBILITY, 0)    // -15
        vm.updateBarthelActivity(BarthelActivity.STAIRS, 0)      // -10
        vm.updateBarthelActivity(BarthelActivity.GROOMING, 0)    // -5
        vm.applyBarthelToProfund()

        val state = vm.uiState.value
        assertEquals(55, state.appliedBarthelScore)
        assertTrue(ProfundCriterion.BARTHEL_UNDER_60 in state.selectedCriteria)
        assertEquals(4, state.result.totalScore)
    }

    @Test
    fun `desmarcar Barthel manualmente limpia el puntaje calculado`() {
        val vm = ProfundViewModel()
        vm.updateBarthelActivity(BarthelActivity.TRANSFERS, 0)
        vm.updateBarthelActivity(BarthelActivity.MOBILITY, 0)
        vm.updateBarthelActivity(BarthelActivity.STAIRS, 0)
        vm.updateBarthelActivity(BarthelActivity.GROOMING, 0)
        vm.applyBarthelToProfund()

        vm.toggleCriterion(ProfundCriterion.BARTHEL_UNDER_60)
        val state = vm.uiState.value
        assertFalse(ProfundCriterion.BARTHEL_UNDER_60 in state.selectedCriteria)
        assertNull(state.appliedBarthelScore)
    }

    @Test
    fun `resetBarthel restaura selecciones a 100 puntos`() {
        val vm = ProfundViewModel()
        vm.updateBarthelActivity(BarthelActivity.FEEDING, 0)
        vm.resetBarthel()
        vm.applyBarthelToProfund()

        val state = vm.uiState.value
        assertEquals(100, state.appliedBarthelScore)
        assertFalse(ProfundCriterion.BARTHEL_UNDER_60 in state.selectedCriteria)
    }

    @Test
    fun `resetAll conserva el ambito seleccionado y limpia criterios y evaluaciones`() {
        val vm = ProfundViewModel()
        vm.selectSetting(CareSetting.PRIMARY_CARE)
        vm.toggleCriterion(ProfundCriterion.DEMENTIA)
        vm.togglePluripathologyCategory(PluripathologyCategory.CATEGORY_A)
        vm.togglePluripathologyCategory(PluripathologyCategory.CATEGORY_C)
        vm.applyPluripathologyAssessment()

        vm.resetAll()
        val state = vm.uiState.value
        assertEquals(CareSetting.PRIMARY_CARE, state.careSetting)
        assertTrue(state.selectedCriteria.isEmpty())
        assertNull(state.appliedPluripathology)
        assertNull(state.appliedBarthelScore)
        assertNull(state.appliedPaliar)
    }

    @Test
    fun `resumen multidimensional incluye escalas aplicadas y alertas`() {
        val vm = ProfundViewModel()
        vm.selectSetting(CareSetting.HOSPITAL_ADMISSION)
        vm.toggleCriterion(ProfundCriterion.ACTIVE_NEOPLASIA) // 6
        vm.toggleCriterion(ProfundCriterion.DEMENTIA) // 3 -> total 9 (alerta)
        vm.updateGijonArea(com.profund.calculator.domain.GijonArea.FAMILY, 5)
        vm.updateGijonArea(com.profund.calculator.domain.GijonArea.SOCIAL_SUPPORT, 5)
        vm.applyGijon() // 13 pts (alerta)

        val summary = vm.buildFullMultidimensionalSummary()
        assertTrue(summary.contains("HIPP — VALORACIÓN MULTIDIMENSIONAL"))
        assertTrue(summary.contains("Ingreso a internación"))
        assertTrue(summary.contains("Valoración Sociofamiliar de Gijón: 13/25 pts"))
        assertTrue(summary.contains("CÁLCULO CONJUNTO DE MORBIMORTALIDAD"))
        assertTrue(summary.contains("ALERTAS CLÍNICAS ACTIVAS"))
        assertEquals(com.profund.calculator.domain.AxisRiskTier.MODERATE, vm.uiState.value.jointMorbimortality.mortalityTier)

        vm.toggleCriterion(ProfundCriterion.AGE_85_OR_OLDER) // +3 -> 12 pts (Riesgo alto >= 11)
        assertEquals(com.profund.calculator.domain.AxisRiskTier.HIGH, vm.uiState.value.jointMorbimortality.mortalityTier)
    }
}
