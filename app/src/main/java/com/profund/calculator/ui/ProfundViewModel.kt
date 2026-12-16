package com.profund.calculator.ui

import androidx.lifecycle.ViewModel
import com.profund.calculator.domain.BarthelActivity
import com.profund.calculator.domain.BarthelCalculator
import com.profund.calculator.domain.CareSetting
import com.profund.calculator.domain.PluripathologyAssessment
import com.profund.calculator.domain.PluripathologyCategory
import com.profund.calculator.domain.PluripathologyEvaluator
import com.profund.calculator.domain.ProfundCalculator
import com.profund.calculator.domain.ProfundCriterion
import com.profund.calculator.domain.ProfundResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class ProfundUiState(
    val selectedCriteria: Set<ProfundCriterion> = emptySet(),
    val careSetting: CareSetting = CareSetting.HOSPITAL_DISCHARGE,
    val barthelSelections: Map<BarthelActivity, Int> = BarthelCalculator.defaultIndependentSelection(),
    val appliedBarthelScore: Int? = null,
    val showBarthelSheet: Boolean = false,
    val draftPluripathologyCategories: Set<PluripathologyCategory> = emptySet(),
    val appliedPluripathology: PluripathologyAssessment? = null,
    val showPluripathologySheet: Boolean = false,
    val activeHelpCriterion: ProfundCriterion? = null,
    val showEvidenceDialog: Boolean = false
) {
    val result: ProfundResult
        get() = ProfundCalculator.calculate(
            selectedCriteria = selectedCriteria,
            setting = careSetting,
            computedBarthelScore = appliedBarthelScore,
            pluripathologyAssessment = appliedPluripathology
        )
}

class ProfundViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ProfundUiState())
    val uiState: StateFlow<ProfundUiState> = _uiState.asStateFlow()

    fun toggleCriterion(criterion: ProfundCriterion) {
        _uiState.update { current ->
            val updated = if (criterion in current.selectedCriteria) {
                current.selectedCriteria - criterion
            } else {
                current.selectedCriteria + criterion
            }
            val clearedBarthel = if (criterion == ProfundCriterion.BARTHEL_UNDER_60) {
                null
            } else {
                current.appliedBarthelScore
            }
            current.copy(
                selectedCriteria = updated,
                appliedBarthelScore = clearedBarthel
            )
        }
    }

    fun selectSetting(setting: CareSetting) {
        _uiState.update { it.copy(careSetting = setting) }
    }

    fun openPluripathologySheet() {
        _uiState.update { current ->
            current.copy(
                draftPluripathologyCategories = current.appliedPluripathology?.selectedCategories
                    ?: current.draftPluripathologyCategories,
                showPluripathologySheet = true
            )
        }
    }

    fun dismissPluripathologySheet() {
        _uiState.update { it.copy(showPluripathologySheet = false) }
    }

    fun togglePluripathologyCategory(category: PluripathologyCategory) {
        _uiState.update { current ->
            val updated = if (category in current.draftPluripathologyCategories) {
                current.draftPluripathologyCategories - category
            } else {
                current.draftPluripathologyCategories + category
            }
            current.copy(draftPluripathologyCategories = updated)
        }
    }

    fun applyPluripathologyAssessment() {
        _uiState.update { current ->
            current.copy(
                appliedPluripathology = PluripathologyEvaluator.evaluate(
                    current.draftPluripathologyCategories
                ),
                showPluripathologySheet = false
            )
        }
    }

    fun clearPluripathologyAssessment() {
        _uiState.update {
            it.copy(
                draftPluripathologyCategories = emptySet(),
                appliedPluripathology = null,
                showPluripathologySheet = false
            )
        }
    }

    fun openHelp(criterion: ProfundCriterion) {
        _uiState.update { it.copy(activeHelpCriterion = criterion) }
    }

    fun dismissHelp() {
        _uiState.update { it.copy(activeHelpCriterion = null) }
    }

    fun openEvidenceDialog() {
        _uiState.update { it.copy(showEvidenceDialog = true) }
    }

    fun dismissEvidenceDialog() {
        _uiState.update { it.copy(showEvidenceDialog = false) }
    }

    fun openBarthelSheet() {
        _uiState.update { it.copy(showBarthelSheet = true) }
    }

    fun dismissBarthelSheet() {
        _uiState.update { it.copy(showBarthelSheet = false) }
    }

    fun updateBarthelActivity(activity: BarthelActivity, points: Int) {
        _uiState.update { current ->
            current.copy(
                barthelSelections = current.barthelSelections + (activity to points)
            )
        }
    }

    fun resetBarthel() {
        _uiState.update { current ->
            current.copy(
                barthelSelections = BarthelCalculator.defaultIndependentSelection()
            )
        }
    }

    fun applyBarthelToProfund() {
        _uiState.update { current ->
            val score = BarthelCalculator.calculateScore(current.barthelSelections)
            val updatedCriteria = if (BarthelCalculator.meetsProfundThreshold(score)) {
                current.selectedCriteria + ProfundCriterion.BARTHEL_UNDER_60
            } else {
                current.selectedCriteria - ProfundCriterion.BARTHEL_UNDER_60
            }
            current.copy(
                selectedCriteria = updatedCriteria,
                appliedBarthelScore = score,
                showBarthelSheet = false
            )
        }
    }

    fun resetAll() {
        _uiState.update { current ->
            ProfundUiState(careSetting = current.careSetting)
        }
    }

    fun buildAnonymousSummary(): String =
        ProfundCalculator.formatAnonymousClinicalSummary(_uiState.value.result)
}
