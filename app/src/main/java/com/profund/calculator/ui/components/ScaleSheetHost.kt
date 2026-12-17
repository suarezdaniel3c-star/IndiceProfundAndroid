package com.profund.calculator.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.profund.calculator.domain.BradenCalculator
import com.profund.calculator.domain.BradenItem
import com.profund.calculator.domain.CharlsonAgeBracket
import com.profund.calculator.domain.CharlsonCalculator
import com.profund.calculator.domain.CharlsonCondition
import com.profund.calculator.domain.ClinicalFrailtyCalculator
import com.profund.calculator.domain.ClinicalFrailtyLevel
import com.profund.calculator.domain.EducationLevel
import com.profund.calculator.domain.GijonArea
import com.profund.calculator.domain.GijonCalculator
import com.profund.calculator.domain.LawtonActivity
import com.profund.calculator.domain.LawtonBrodyCalculator
import com.profund.calculator.domain.MmseCalculator
import com.profund.calculator.domain.MmseDomain
import com.profund.calculator.domain.MmseVariant
import com.profund.calculator.domain.MnaSfCalculator
import com.profund.calculator.domain.MnaSfItem
import com.profund.calculator.domain.PaliarCalculator
import com.profund.calculator.domain.PaliarCriterion
import com.profund.calculator.domain.PfeifferCalculator
import com.profund.calculator.domain.PfeifferQuestion
import com.profund.calculator.domain.ProfunctionCalculator
import com.profund.calculator.domain.ProfunctionCriterion
import com.profund.calculator.domain.ReferenceSex
import com.profund.calculator.domain.ScaleId
import com.profund.calculator.domain.YesavageCalculator
import com.profund.calculator.domain.YesavageItem
import com.profund.calculator.domain.ZaritCalculator
import com.profund.calculator.domain.ZaritFrequency
import com.profund.calculator.domain.ZaritShortItem
import com.profund.calculator.ui.ProfundUiState
import com.profund.calculator.ui.ProfundViewModel

@Composable
fun ScaleSheetHost(
    scaleId: ScaleId,
    state: ProfundUiState,
    viewModel: ProfundViewModel
) {
    val onDismiss = { viewModel.dismissScaleSheet() }
    val onClear = { viewModel.clearScale(scaleId) }

    when (scaleId) {
        ScaleId.PALIAR -> {
            val preview = PaliarCalculator.calculate(state.paliarCriteria)
            ScaleModalScaffold(
                title = scaleId.title,
                subtitle = scaleId.subtitle,
                liveScoreTitle = "Puntaje: ${preview.formattedScore} / 21 · ${preview.riskLevel.label}",
                liveScoreDetail = "Mortalidad estimada: ${preview.riskLevel.sixMonthMortality}",
                isAlert = preview.riskLevel.isAlert,
                onClear = onClear,
                onApply = { viewModel.applyPaliar() },
                onDismiss = onDismiss
            ) {
                items(PaliarCriterion.entries, key = { it.name }) { criterion ->
                    val ptsText = if (criterion.points % 1.0 == 0.0) {
                        "+${criterion.points.toInt()} pts"
                    } else {
                        "+${criterion.points.toString().replace('.', ',')} pts"
                    }
                    ScaleCheckItemCard(
                        title = criterion.title,
                        subtitle = criterion.description,
                        pointsLabel = ptsText,
                        checked = criterion in state.paliarCriteria,
                        onToggle = { viewModel.togglePaliarCriterion(criterion) }
                    )
                }
            }
        }

        ScaleId.CHARLSON -> {
            val preview = CharlsonCalculator.calculate(state.charlsonConditions, state.charlsonAge)
            ScaleModalScaffold(
                title = scaleId.title,
                subtitle = scaleId.subtitle,
                liveScoreTitle = "Puntaje total: ${preview.totalScore} pts (Comorbilidad ${preview.comorbidityScore} + Edad ${preview.agePoints})",
                liveScoreDetail = "Supervivencia estimada a 10 años: ${preview.estimatedTenYearSurvivalPercent}%",
                isAlert = preview.isAlert,
                onClear = onClear,
                onApply = { viewModel.applyCharlson() },
                onDismiss = onDismiss,
                headerExtra = {
                    ScaleChoiceChipsRow(
                        label = "Ajuste por edad",
                        options = CharlsonAgeBracket.entries,
                        selected = state.charlsonAge,
                        optionLabel = { "${it.label} (+${it.points})" },
                        onSelect = { viewModel.selectCharlsonAge(it) }
                    )
                }
            ) {
                items(CharlsonCondition.entries, key = { it.name }) { condition ->
                    ScaleCheckItemCard(
                        title = condition.title,
                        subtitle = null,
                        pointsLabel = "+${condition.points} pts",
                        checked = condition in state.charlsonConditions,
                        onToggle = { viewModel.toggleCharlsonCondition(condition) }
                    )
                }
            }
        }

        ScaleId.LAWTON_BRODY -> {
            val preview = LawtonBrodyCalculator.calculate(state.lawtonSelections, state.lawtonSex)
            ScaleModalScaffold(
                title = scaleId.title,
                subtitle = scaleId.subtitle,
                liveScoreTitle = "Puntaje: ${preview.totalScore} / 8 pts",
                liveScoreDetail = preview.interpretation,
                isAlert = preview.isAlert,
                onClear = onClear,
                onApply = { viewModel.applyLawton() },
                onDismiss = onDismiss,
                headerExtra = {
                    ScaleChoiceChipsRow(
                        label = "Punto de corte de referencia",
                        options = ReferenceSex.entries,
                        selected = state.lawtonSex,
                        optionLabel = { it.label },
                        onSelect = { viewModel.selectLawtonSex(it) }
                    )
                }
            ) {
                items(LawtonActivity.entries, key = { it.name }) { activity ->
                    ScaleOptionGroupCard(
                        title = activity.title,
                        options = activity.options.map { (pts, txt) -> pts to "$pts pt · $txt" },
                        selectedValue = state.lawtonSelections[activity] ?: 1,
                        onSelect = { viewModel.updateLawtonActivity(activity, it) }
                    )
                }
            }
        }

        ScaleId.PROFUNCTION -> {
            val preview = ProfunctionCalculator.calculate(state.profunctionCriteria)
            ScaleModalScaffold(
                title = scaleId.title,
                subtitle = scaleId.subtitle,
                liveScoreTitle = "Puntaje: ${preview.totalScore} / 7 · ${preview.riskLevel.label}",
                liveScoreDetail = preview.riskLevel.declineProbability,
                isAlert = preview.riskLevel.isAlert,
                onClear = onClear,
                onApply = { viewModel.applyProfunction() },
                onDismiss = onDismiss
            ) {
                items(ProfunctionCriterion.entries, key = { it.name }) { criterion ->
                    ScaleCheckItemCard(
                        title = criterion.title,
                        subtitle = criterion.detail,
                        pointsLabel = "+1 pt",
                        checked = criterion in state.profunctionCriteria,
                        onToggle = { viewModel.toggleProfunctionCriterion(criterion) }
                    )
                }
            }
        }

        ScaleId.CLINICAL_FRAILTY -> {
            val preview = ClinicalFrailtyCalculator.evaluate(state.cfsLevel)
            ScaleModalScaffold(
                title = scaleId.title,
                subtitle = "${scaleId.subtitle}. Complementa el fenotipo de fragilidad de Fried.",
                liveScoreTitle = "Nivel seleccionado: CFS ${preview.level.score} / 9",
                liveScoreDetail = preview.interpretation,
                isAlert = preview.isAlert,
                onClear = onClear,
                onApply = { viewModel.applyCfs() },
                onDismiss = onDismiss
            ) {
                item(key = "cfs_options") {
                    ScaleOptionGroupCard(
                        title = "Selecciona el nivel clínico basal (2 semanas previas)",
                        options = ClinicalFrailtyLevel.entries.map { it to "${it.title} — ${it.description}" },
                        selectedValue = state.cfsLevel,
                        onSelect = { viewModel.selectCfsLevel(it) }
                    )
                }
            }
        }

        ScaleId.PFEIFFER -> {
            val preview = PfeifferCalculator.calculate(state.pfeifferErrors, state.pfeifferEducation)
            ScaleModalScaffold(
                title = scaleId.title,
                subtitle = "Marca las preguntas que el paciente responde de forma INCORRECTA.",
                liveScoreTitle = "Errores brutos: ${preview.rawErrors}/10 (ajustado: ${preview.adjustedErrors})",
                liveScoreDetail = preview.interpretation,
                isAlert = preview.isAlert,
                onClear = onClear,
                onApply = { viewModel.applyPfeiffer() },
                onDismiss = onDismiss,
                headerExtra = {
                    ScaleChoiceChipsRow(
                        label = "Nivel educativo",
                        options = EducationLevel.entries,
                        selected = state.pfeifferEducation,
                        optionLabel = { it.label },
                        onSelect = { viewModel.selectPfeifferEducation(it) }
                    )
                }
            ) {
                items(PfeifferQuestion.entries, key = { it.name }) { question ->
                    ScaleCheckItemCard(
                        title = question.title,
                        subtitle = "Marcar si respondió incorrectamente o no sabe",
                        pointsLabel = "+1 error",
                        checked = question in state.pfeifferErrors,
                        onToggle = { viewModel.togglePfeifferError(question) }
                    )
                }
            }
        }

        ScaleId.MMSE -> {
            val preview = MmseCalculator.calculate(state.mmseScores, state.mmseVariant)
            ScaleModalScaffold(
                title = scaleId.title,
                subtitle = scaleId.subtitle,
                liveScoreTitle = "Puntaje: ${preview.totalScore} / ${preview.variant.maxScore} pts",
                liveScoreDetail = preview.interpretation,
                isAlert = preview.isAlert,
                onClear = onClear,
                onApply = { viewModel.applyMmse() },
                onDismiss = onDismiss,
                headerExtra = {
                    ScaleChoiceChipsRow(
                        label = "Versión aplicada",
                        options = MmseVariant.entries,
                        selected = state.mmseVariant,
                        optionLabel = { it.label },
                        onSelect = { viewModel.selectMmseVariant(it) }
                    )
                }
            ) {
                items(MmseDomain.entries, key = { it.name }) { domain ->
                    val max = MmseCalculator.maxPointsFor(domain, state.mmseVariant)
                    val score = state.mmseScores[domain] ?: max
                    DomainStepperCard(
                        title = domain.title,
                        score = score,
                        maxScore = max,
                        onDecrement = { viewModel.updateMmseDomain(domain, -1) },
                        onIncrement = { viewModel.updateMmseDomain(domain, +1) }
                    )
                }
            }
        }

        ScaleId.YESAVAGE -> {
            val preview = YesavageCalculator.calculate(state.yesavageAnswers)
            ScaleModalScaffold(
                title = scaleId.title,
                subtitle = "Evalúa cómo se sintió el paciente durante la última semana.",
                liveScoreTitle = "Puntaje: ${preview.score} / 15 pts",
                liveScoreDetail = preview.interpretation,
                isAlert = preview.isAlert,
                onClear = onClear,
                onApply = { viewModel.applyYesavage() },
                onDismiss = onDismiss
            ) {
                items(YesavageItem.entries, key = { it.name }) { item ->
                    val answeredYes = state.yesavageAnswers[item] ?: !item.depressiveAnswerIsYes
                    val yesLabel = if (item.depressiveAnswerIsYes) "Sí (+1 pt)" else "Sí (0 pts)"
                    val noLabel = if (!item.depressiveAnswerIsYes) "No (+1 pt)" else "No (0 pts)"
                    ScaleOptionGroupCard(
                        title = item.question,
                        options = listOf(true to yesLabel, false to noLabel),
                        selectedValue = answeredYes,
                        onSelect = { viewModel.setYesavageAnswer(item, it) }
                    )
                }
            }
        }

        ScaleId.GIJON -> {
            val preview = GijonCalculator.calculate(state.gijonSelections)
            ScaleModalScaffold(
                title = scaleId.title,
                subtitle = scaleId.subtitle,
                liveScoreTitle = "Puntaje: ${preview.totalScore} / 25 pts",
                liveScoreDetail = preview.interpretation,
                isAlert = preview.isAlert,
                onClear = onClear,
                onApply = { viewModel.applyGijon() },
                onDismiss = onDismiss
            ) {
                items(GijonArea.entries, key = { it.name }) { area ->
                    ScaleOptionGroupCard(
                        title = area.title,
                        options = area.options,
                        selectedValue = state.gijonSelections[area] ?: 1,
                        onSelect = { viewModel.updateGijonArea(area, it) }
                    )
                }
            }
        }

        ScaleId.ZARIT -> {
            val preview = ZaritCalculator.calculate(state.zaritSelections)
            ScaleModalScaffold(
                title = scaleId.title,
                subtitle = scaleId.subtitle,
                liveScoreTitle = "Puntaje: ${preview.totalScore} / 35 pts",
                liveScoreDetail = preview.interpretation,
                isAlert = preview.isAlert,
                onClear = onClear,
                onApply = { viewModel.applyZarit() },
                onDismiss = onDismiss
            ) {
                items(ZaritShortItem.entries, key = { it.name }) { item ->
                    ScaleOptionGroupCard(
                        title = item.title,
                        options = ZaritFrequency.entries.map { it.points to it.label },
                        selectedValue = state.zaritSelections[item] ?: 1,
                        onSelect = { viewModel.updateZaritItem(item, it) }
                    )
                }
            }
        }

        ScaleId.MNA_SF -> {
            val preview = MnaSfCalculator.calculate(state.mnaSfSelections)
            ScaleModalScaffold(
                title = scaleId.title,
                subtitle = scaleId.subtitle,
                liveScoreTitle = "Puntaje: ${preview.totalScore} / 14 pts",
                liveScoreDetail = preview.interpretation,
                isAlert = preview.isAlert,
                onClear = onClear,
                onApply = { viewModel.applyMnaSf() },
                onDismiss = onDismiss
            ) {
                items(MnaSfItem.entries, key = { it.name }) { item ->
                    ScaleOptionGroupCard(
                        title = item.title,
                        options = item.options,
                        selectedValue = state.mnaSfSelections[item] ?: item.options.first().first,
                        onSelect = { viewModel.updateMnaSfItem(item, it) }
                    )
                }
            }
        }

        ScaleId.BRADEN -> {
            val preview = BradenCalculator.calculate(state.bradenSelections)
            ScaleModalScaffold(
                title = scaleId.title,
                subtitle = scaleId.subtitle,
                liveScoreTitle = "Puntaje: ${preview.totalScore} / 23 pts",
                liveScoreDetail = preview.interpretation,
                isAlert = preview.isAlert,
                onClear = onClear,
                onApply = { viewModel.applyBraden() },
                onDismiss = onDismiss
            ) {
                items(BradenItem.entries, key = { it.name }) { item ->
                    ScaleOptionGroupCard(
                        title = item.title,
                        options = item.options,
                        selectedValue = state.bradenSelections[item] ?: item.options.first().first,
                        onSelect = { viewModel.updateBradenItem(item, it) }
                    )
                }
            }
        }

        ScaleId.BARTHEL -> Unit // Handled by BarthelSheet
    }
}

@Composable
private fun DomainStepperCard(
    title: String,
    score: Int,
    maxScore: Int,
    onDecrement: () -> Unit,
    onIncrement: () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.48f)
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = "$score / $maxScore puntos",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                FilledTonalIconButton(
                    onClick = onDecrement,
                    enabled = score > 0,
                    modifier = Modifier
                        .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
                        .semantics { contentDescription = "Restar 1 punto en $title" }
                ) {
                    Icon(imageVector = Icons.Rounded.Remove, contentDescription = null)
                }
                Text(
                    text = "$score",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 10.dp)
                )
                FilledTonalIconButton(
                    onClick = onIncrement,
                    enabled = score < maxScore,
                    modifier = Modifier
                        .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
                        .semantics { contentDescription = "Sumar 1 punto en $title" }
                ) {
                    Icon(imageVector = Icons.Rounded.Add, contentDescription = null)
                }
            }
        }
    }
}
