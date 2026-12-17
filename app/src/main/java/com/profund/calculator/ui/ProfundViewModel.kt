package com.profund.calculator.ui

import androidx.lifecycle.ViewModel
import com.profund.calculator.domain.BarthelActivity
import com.profund.calculator.domain.BarthelCalculator
import com.profund.calculator.domain.BradenCalculator
import com.profund.calculator.domain.BradenItem
import com.profund.calculator.domain.BradenResult
import com.profund.calculator.domain.CareSetting
import com.profund.calculator.domain.CharlsonAgeBracket
import com.profund.calculator.domain.CharlsonCalculator
import com.profund.calculator.domain.CharlsonCondition
import com.profund.calculator.domain.CharlsonResult
import com.profund.calculator.domain.ClinicalFrailtyCalculator
import com.profund.calculator.domain.ClinicalFrailtyLevel
import com.profund.calculator.domain.ClinicalFrailtyResult
import com.profund.calculator.domain.EducationLevel
import com.profund.calculator.domain.GijonArea
import com.profund.calculator.domain.GijonCalculator
import com.profund.calculator.domain.GijonResult
import com.profund.calculator.domain.JointMorbimortalityCalculator
import com.profund.calculator.domain.JointMorbimortalityResult
import com.profund.calculator.domain.LawtonActivity
import com.profund.calculator.domain.LawtonBrodyCalculator
import com.profund.calculator.domain.LawtonResult
import com.profund.calculator.domain.MmseCalculator
import com.profund.calculator.domain.MmseDomain
import com.profund.calculator.domain.MmseResult
import com.profund.calculator.domain.MmseVariant
import com.profund.calculator.domain.MnaSfCalculator
import com.profund.calculator.domain.MnaSfItem
import com.profund.calculator.domain.MnaSfResult
import com.profund.calculator.domain.MultidimensionalSummaryFormatter
import com.profund.calculator.domain.PaliarCalculator
import com.profund.calculator.domain.PaliarCriterion
import com.profund.calculator.domain.PaliarResult
import com.profund.calculator.domain.PfeifferCalculator
import com.profund.calculator.domain.PfeifferQuestion
import com.profund.calculator.domain.PfeifferResult
import com.profund.calculator.domain.PluripathologyAssessment
import com.profund.calculator.domain.PluripathologyCategory
import com.profund.calculator.domain.PluripathologyEvaluator
import com.profund.calculator.domain.ProfunctionCalculator
import com.profund.calculator.domain.ProfunctionCriterion
import com.profund.calculator.domain.ProfunctionResult
import com.profund.calculator.domain.ProfundCalculator
import com.profund.calculator.domain.ProfundCriterion
import com.profund.calculator.domain.ProfundResult
import com.profund.calculator.domain.ReferenceSex
import com.profund.calculator.domain.ScaleDimension
import com.profund.calculator.domain.ScaleId
import com.profund.calculator.domain.ScaleStatusSummary
import com.profund.calculator.domain.YesavageCalculator
import com.profund.calculator.domain.YesavageItem
import com.profund.calculator.domain.YesavageResult
import com.profund.calculator.domain.ZaritCalculator
import com.profund.calculator.domain.ZaritResult
import com.profund.calculator.domain.ZaritShortItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

enum class AppTab(val label: String) {
    PROFUND("PROFUND"),
    SCALES("Escalas"),
    SUMMARY("Resumen"),
    EVIDENCE("Evidencia")
}

data class ProfundUiState(
    val selectedTab: AppTab = AppTab.PROFUND,
    val selectedDimensionFilter: ScaleDimension? = null,
    val onlyRecommendedForSetting: Boolean = false,
    val selectedCriteria: Set<ProfundCriterion> = emptySet(),
    val careSetting: CareSetting = CareSetting.HOSPITAL_DISCHARGE,
    val barthelSelections: Map<BarthelActivity, Int> = BarthelCalculator.defaultIndependentSelection(),
    val appliedBarthelScore: Int? = null,
    val showBarthelSheet: Boolean = false,
    val draftPluripathologyCategories: Set<PluripathologyCategory> = emptySet(),
    val appliedPluripathology: PluripathologyAssessment? = null,
    val showPluripathologySheet: Boolean = false,
    val activeHelpCriterion: ProfundCriterion? = null,
    val showEvidenceDialog: Boolean = false,
    val activeScaleSheet: ScaleId? = null,

    // Complementary scale drafts & applied results
    val paliarCriteria: Set<PaliarCriterion> = emptySet(),
    val appliedPaliar: PaliarResult? = null,

    val charlsonConditions: Set<CharlsonCondition> = emptySet(),
    val charlsonAge: CharlsonAgeBracket = CharlsonAgeBracket.AGE_70_79,
    val appliedCharlson: CharlsonResult? = null,

    val lawtonSelections: Map<LawtonActivity, Int> = LawtonBrodyCalculator.defaultIndependentSelection(),
    val lawtonSex: ReferenceSex = ReferenceSex.FEMALE,
    val appliedLawton: LawtonResult? = null,

    val profunctionCriteria: Set<ProfunctionCriterion> = emptySet(),
    val appliedProfunction: ProfunctionResult? = null,

    val cfsLevel: ClinicalFrailtyLevel = ClinicalFrailtyLevel.MANAGING_WELL,
    val appliedCfs: ClinicalFrailtyResult? = null,

    val pfeifferErrors: Set<PfeifferQuestion> = emptySet(),
    val pfeifferEducation: EducationLevel = EducationLevel.STANDARD,
    val appliedPfeiffer: PfeifferResult? = null,

    val mmseVariant: MmseVariant = MmseVariant.MMSE_30,
    val mmseScores: Map<MmseDomain, Int> = MmseCalculator.defaultFullScores(MmseVariant.MMSE_30),
    val appliedMmse: MmseResult? = null,

    val yesavageAnswers: Map<YesavageItem, Boolean> = YesavageCalculator.defaultNormalSelections(),
    val appliedYesavage: YesavageResult? = null,

    val gijonSelections: Map<GijonArea, Int> = GijonCalculator.defaultSelection(),
    val appliedGijon: GijonResult? = null,

    val zaritSelections: Map<ZaritShortItem, Int> = ZaritCalculator.defaultSelection(),
    val appliedZarit: ZaritResult? = null,

    val mnaSfSelections: Map<MnaSfItem, Int> = MnaSfCalculator.defaultNormalSelection(),
    val appliedMnaSf: MnaSfResult? = null,

    val bradenSelections: Map<BradenItem, Int> = BradenCalculator.defaultNoRiskSelection(),
    val appliedBraden: BradenResult? = null
) {
    val result: ProfundResult
        get() = ProfundCalculator.calculate(
            selectedCriteria = selectedCriteria,
            setting = careSetting,
            computedBarthelScore = appliedBarthelScore,
            pluripathologyAssessment = appliedPluripathology
        )

    val evaluatedScaleSummaries: List<ScaleStatusSummary>
        get() = buildEvaluatedScaleSummaries()

    val totalAlertCount: Int
        get() = (if (result.isHighRiskAlert) 1 else 0) + evaluatedScaleSummaries.count { it.isAlert }

    val jointMorbimortality: JointMorbimortalityResult
        get() = JointMorbimortalityCalculator.calculate(
            profundResult = result,
            paliarResult = appliedPaliar,
            charlsonResult = appliedCharlson,
            appliedBarthelScore = appliedBarthelScore,
            lawtonResult = appliedLawton,
            profunctionResult = appliedProfunction,
            cfsResult = appliedCfs,
            pfeifferResult = appliedPfeiffer,
            mmseResult = appliedMmse,
            yesavageResult = appliedYesavage,
            gijonResult = appliedGijon,
            zaritResult = appliedZarit,
            mnaSfResult = appliedMnaSf,
            bradenResult = appliedBraden
        )

    fun summaryFor(scaleId: ScaleId): ScaleStatusSummary? = when (scaleId) {
        ScaleId.PALIAR -> appliedPaliar?.let {
            ScaleStatusSummary(scaleId, "${it.formattedScore}/21 pts", "${it.riskLevel.label} (${it.riskLevel.sixMonthMortality})", it.riskLevel.isAlert)
        }
        ScaleId.CHARLSON -> appliedCharlson?.let {
            ScaleStatusSummary(scaleId, "${it.totalScore} pts", "Supervivencia 10 años: ${it.estimatedTenYearSurvivalPercent}%", it.isAlert)
        }
        ScaleId.BARTHEL -> appliedBarthelScore?.let {
            ScaleStatusSummary(
                scaleId,
                "$it/100 pts",
                BarthelCalculator.dependencyCategory(it),
                BarthelCalculator.meetsProfundThreshold(it)
            )
        }
        ScaleId.LAWTON_BRODY -> appliedLawton?.let {
            ScaleStatusSummary(scaleId, "${it.totalScore}/8 pts", it.interpretation, it.isAlert)
        }
        ScaleId.PROFUNCTION -> appliedProfunction?.let {
            ScaleStatusSummary(scaleId, "${it.totalScore}/7 pts", "${it.riskLevel.label} (${it.riskLevel.declineProbability})", it.riskLevel.isAlert)
        }
        ScaleId.CLINICAL_FRAILTY -> appliedCfs?.let {
            ScaleStatusSummary(scaleId, "CFS ${it.level.score}/9", it.interpretation, it.isAlert)
        }
        ScaleId.PFEIFFER -> appliedPfeiffer?.let {
            ScaleStatusSummary(scaleId, "${it.rawErrors} errores (aj. ${it.adjustedErrors})", it.interpretation, it.isAlert)
        }
        ScaleId.MMSE -> appliedMmse?.let {
            ScaleStatusSummary(scaleId, "${it.totalScore}/${it.variant.maxScore} pts", it.interpretation, it.isAlert)
        }
        ScaleId.YESAVAGE -> appliedYesavage?.let {
            ScaleStatusSummary(scaleId, "${it.score}/15 pts", it.interpretation, it.isAlert)
        }
        ScaleId.GIJON -> appliedGijon?.let {
            ScaleStatusSummary(scaleId, "${it.totalScore}/25 pts", it.interpretation, it.isAlert)
        }
        ScaleId.ZARIT -> appliedZarit?.let {
            ScaleStatusSummary(scaleId, "${it.totalScore}/35 pts", it.interpretation, it.isAlert)
        }
        ScaleId.MNA_SF -> appliedMnaSf?.let {
            ScaleStatusSummary(scaleId, "${it.totalScore}/14 pts", it.interpretation, it.isAlert)
        }
        ScaleId.BRADEN -> appliedBraden?.let {
            ScaleStatusSummary(scaleId, "${it.totalScore}/23 pts", it.interpretation, it.isAlert)
        }
    }

    private fun buildEvaluatedScaleSummaries(): List<ScaleStatusSummary> =
        ScaleId.entries.mapNotNull { summaryFor(it) }
}

class ProfundViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ProfundUiState())
    val uiState: StateFlow<ProfundUiState> = _uiState.asStateFlow()

    // ---- Navigation & Filters ----

    fun selectTab(tab: AppTab) {
        _uiState.update { it.copy(selectedTab = tab) }
    }

    fun selectDimensionFilter(dimension: ScaleDimension?) {
        _uiState.update { it.copy(selectedDimensionFilter = dimension) }
    }

    fun toggleOnlyRecommendedForSetting() {
        _uiState.update { it.copy(onlyRecommendedForSetting = !it.onlyRecommendedForSetting) }
    }

    // ---- Core PROFUND ----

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

    // ---- Pluripathology A-H ----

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

    // ---- Help & Evidence ----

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

    // ---- Barthel ----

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

    // ---- Complementary Scales Sheet Launcher ----

    fun openScaleSheet(scaleId: ScaleId) {
        if (scaleId == ScaleId.BARTHEL) {
            openBarthelSheet()
            return
        }
        _uiState.update { current ->
            // Pre-link known PROFUND/Barthel/Gijon/A-H criteria when opening PROFUNCTION for the first time
            val prelinkedProfunction = if (scaleId == ScaleId.PROFUNCTION && current.appliedProfunction == null) {
                buildSet {
                    addAll(current.profunctionCriteria)
                    if (ProfundCriterion.AGE_85_OR_OLDER in current.selectedCriteria) add(ProfunctionCriterion.AGE_85_OR_OLDER)
                    if (ProfundCriterion.SEVERE_DYSPNEA in current.selectedCriteria) add(ProfunctionCriterion.SEVERE_DYSPNEA)
                    if (ProfundCriterion.BARTHEL_UNDER_60 in current.selectedCriteria) add(ProfunctionCriterion.BARTHEL_UNDER_60)
                    if ((current.appliedPluripathology?.categoryCount ?: 0) >= 4) add(ProfunctionCriterion.FOUR_OR_MORE_CATEGORIES)
                    if (current.appliedGijon?.isAlert == true) add(ProfunctionCriterion.SOCIAL_RISK)
                }
            } else {
                current.profunctionCriteria
            }
            current.copy(
                activeScaleSheet = scaleId,
                profunctionCriteria = prelinkedProfunction
            )
        }
    }

    fun dismissScaleSheet() {
        _uiState.update { it.copy(activeScaleSheet = null) }
    }

    fun clearScale(scaleId: ScaleId) {
        _uiState.update { current ->
            when (scaleId) {
                ScaleId.PALIAR -> current.copy(paliarCriteria = emptySet(), appliedPaliar = null, activeScaleSheet = null)
                ScaleId.CHARLSON -> current.copy(charlsonConditions = emptySet(), appliedCharlson = null, activeScaleSheet = null)
                ScaleId.BARTHEL -> current.copy(barthelSelections = BarthelCalculator.defaultIndependentSelection(), appliedBarthelScore = null, showBarthelSheet = false)
                ScaleId.LAWTON_BRODY -> current.copy(lawtonSelections = LawtonBrodyCalculator.defaultIndependentSelection(), appliedLawton = null, activeScaleSheet = null)
                ScaleId.PROFUNCTION -> current.copy(profunctionCriteria = emptySet(), appliedProfunction = null, activeScaleSheet = null)
                ScaleId.CLINICAL_FRAILTY -> current.copy(cfsLevel = ClinicalFrailtyLevel.MANAGING_WELL, appliedCfs = null, activeScaleSheet = null)
                ScaleId.PFEIFFER -> current.copy(pfeifferErrors = emptySet(), appliedPfeiffer = null, activeScaleSheet = null)
                ScaleId.MMSE -> current.copy(mmseScores = MmseCalculator.defaultFullScores(current.mmseVariant), appliedMmse = null, activeScaleSheet = null)
                ScaleId.YESAVAGE -> current.copy(yesavageAnswers = YesavageCalculator.defaultNormalSelections(), appliedYesavage = null, activeScaleSheet = null)
                ScaleId.GIJON -> current.copy(gijonSelections = GijonCalculator.defaultSelection(), appliedGijon = null, activeScaleSheet = null)
                ScaleId.ZARIT -> current.copy(zaritSelections = ZaritCalculator.defaultSelection(), appliedZarit = null, activeScaleSheet = null)
                ScaleId.MNA_SF -> current.copy(mnaSfSelections = MnaSfCalculator.defaultNormalSelection(), appliedMnaSf = null, activeScaleSheet = null)
                ScaleId.BRADEN -> current.copy(bradenSelections = BradenCalculator.defaultNoRiskSelection(), appliedBraden = null, activeScaleSheet = null)
            }
        }
    }

    // ---- PALIAR ----
    fun togglePaliarCriterion(criterion: PaliarCriterion) {
        _uiState.update { it.copy(paliarCriteria = it.paliarCriteria.toggle(criterion)) }
    }

    fun applyPaliar() {
        _uiState.update {
            it.copy(appliedPaliar = PaliarCalculator.calculate(it.paliarCriteria), activeScaleSheet = null)
        }
    }

    // ---- Charlson ----
    fun toggleCharlsonCondition(condition: CharlsonCondition) {
        _uiState.update { it.copy(charlsonConditions = it.charlsonConditions.toggle(condition)) }
    }

    fun selectCharlsonAge(bracket: CharlsonAgeBracket) {
        _uiState.update { it.copy(charlsonAge = bracket) }
    }

    fun applyCharlson() {
        _uiState.update {
            it.copy(
                appliedCharlson = CharlsonCalculator.calculate(it.charlsonConditions, it.charlsonAge),
                activeScaleSheet = null
            )
        }
    }

    // ---- Lawton & Brody ----
    fun updateLawtonActivity(activity: LawtonActivity, points: Int) {
        _uiState.update { it.copy(lawtonSelections = it.lawtonSelections + (activity to points)) }
    }

    fun selectLawtonSex(sex: ReferenceSex) {
        _uiState.update { it.copy(lawtonSex = sex) }
    }

    fun applyLawton() {
        _uiState.update {
            it.copy(
                appliedLawton = LawtonBrodyCalculator.calculate(it.lawtonSelections, it.lawtonSex),
                activeScaleSheet = null
            )
        }
    }

    // ---- PROFUNCTION ----
    fun toggleProfunctionCriterion(criterion: ProfunctionCriterion) {
        _uiState.update { it.copy(profunctionCriteria = it.profunctionCriteria.toggle(criterion)) }
    }

    fun applyProfunction() {
        _uiState.update {
            it.copy(
                appliedProfunction = ProfunctionCalculator.calculate(it.profunctionCriteria),
                activeScaleSheet = null
            )
        }
    }

    // ---- CFS ----
    fun selectCfsLevel(level: ClinicalFrailtyLevel) {
        _uiState.update { it.copy(cfsLevel = level) }
    }

    fun applyCfs() {
        _uiState.update {
            it.copy(appliedCfs = ClinicalFrailtyCalculator.evaluate(it.cfsLevel), activeScaleSheet = null)
        }
    }

    // ---- Pfeiffer ----
    fun togglePfeifferError(question: PfeifferQuestion) {
        _uiState.update { it.copy(pfeifferErrors = it.pfeifferErrors.toggle(question)) }
    }

    fun selectPfeifferEducation(level: EducationLevel) {
        _uiState.update { it.copy(pfeifferEducation = level) }
    }

    fun applyPfeiffer() {
        _uiState.update {
            it.copy(
                appliedPfeiffer = PfeifferCalculator.calculate(it.pfeifferErrors, it.pfeifferEducation),
                activeScaleSheet = null
            )
        }
    }

    // ---- MMSE / MEC ----
    fun selectMmseVariant(variant: MmseVariant) {
        _uiState.update {
            it.copy(mmseVariant = variant, mmseScores = MmseCalculator.defaultFullScores(variant))
        }
    }

    fun updateMmseDomain(domain: MmseDomain, delta: Int) {
        _uiState.update { current ->
            val max = MmseCalculator.maxPointsFor(domain, current.mmseVariant)
            val currentVal = current.mmseScores[domain] ?: max
            val updatedVal = (currentVal + delta).coerceIn(0, max)
            current.copy(mmseScores = current.mmseScores + (domain to updatedVal))
        }
    }

    fun applyMmse() {
        _uiState.update {
            it.copy(
                appliedMmse = MmseCalculator.calculate(it.mmseScores, it.mmseVariant),
                activeScaleSheet = null
            )
        }
    }

    // ---- Yesavage ----
    fun setYesavageAnswer(item: YesavageItem, answeredYes: Boolean) {
        _uiState.update { it.copy(yesavageAnswers = it.yesavageAnswers + (item to answeredYes)) }
    }

    fun applyYesavage() {
        _uiState.update {
            it.copy(
                appliedYesavage = YesavageCalculator.calculate(it.yesavageAnswers),
                activeScaleSheet = null
            )
        }
    }

    // ---- Gijón ----
    fun updateGijonArea(area: GijonArea, points: Int) {
        _uiState.update { it.copy(gijonSelections = it.gijonSelections + (area to points)) }
    }

    fun applyGijon() {
        _uiState.update {
            it.copy(appliedGijon = GijonCalculator.calculate(it.gijonSelections), activeScaleSheet = null)
        }
    }

    // ---- Zarit ----
    fun updateZaritItem(item: ZaritShortItem, points: Int) {
        _uiState.update { it.copy(zaritSelections = it.zaritSelections + (item to points)) }
    }

    fun applyZarit() {
        _uiState.update {
            it.copy(appliedZarit = ZaritCalculator.calculate(it.zaritSelections), activeScaleSheet = null)
        }
    }

    // ---- MNA-SF ----
    fun updateMnaSfItem(item: MnaSfItem, points: Int) {
        _uiState.update { it.copy(mnaSfSelections = it.mnaSfSelections + (item to points)) }
    }

    fun applyMnaSf() {
        _uiState.update {
            it.copy(appliedMnaSf = MnaSfCalculator.calculate(it.mnaSfSelections), activeScaleSheet = null)
        }
    }

    // ---- Braden ----
    fun updateBradenItem(item: BradenItem, points: Int) {
        _uiState.update { it.copy(bradenSelections = it.bradenSelections + (item to points)) }
    }

    fun applyBraden() {
        _uiState.update {
            it.copy(appliedBraden = BradenCalculator.calculate(it.bradenSelections), activeScaleSheet = null)
        }
    }

    // ---- Reset & Summaries ----

    fun resetAll() {
        _uiState.update { current ->
            ProfundUiState(
                selectedTab = current.selectedTab,
                careSetting = current.careSetting
            )
        }
    }

    fun buildAnonymousSummary(): String =
        ProfundCalculator.formatAnonymousClinicalSummary(_uiState.value.result)

    fun buildFullMultidimensionalSummary(): String {
        val current = _uiState.value
        return MultidimensionalSummaryFormatter.formatFullClinicalSummary(
            profundResult = current.result,
            scaleSummaries = current.evaluatedScaleSummaries,
            jointMorbimortality = current.jointMorbimortality
        )
    }

    private fun <T> Set<T>.toggle(item: T): Set<T> =
        if (item in this) this - item else this + item
}
