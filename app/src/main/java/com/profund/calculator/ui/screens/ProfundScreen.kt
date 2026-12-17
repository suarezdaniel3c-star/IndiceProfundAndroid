package com.profund.calculator.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.FactCheck
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.profund.calculator.domain.CareSetting
import com.profund.calculator.domain.PluripathologyAssessment
import com.profund.calculator.domain.ProfundCriterion
import com.profund.calculator.ui.ProfundUiState
import com.profund.calculator.ui.components.CriterionItemCard
import com.profund.calculator.ui.components.ResultCard

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProfundTabContent(
    state: ProfundUiState,
    onSelectSetting: (CareSetting) -> Unit,
    onOpenPluripathology: () -> Unit,
    onToggleCriterion: (ProfundCriterion) -> Unit,
    onShowHelp: (ProfundCriterion) -> Unit,
    onOpenBarthel: () -> Unit,
    onCopySummary: () -> Unit,
    onGoToRecommendedScales: () -> Unit,
    onGoToSummary: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item(key = "pluripathology_banner") {
            PluripathologyBannerCard(
                assessment = state.appliedPluripathology,
                onOpenFilter = onOpenPluripathology
            )
        }

        item(key = "setting_selector") {
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Momento y ámbito asistencial",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.semantics { heading() }
                )
                Spacer(modifier = Modifier.height(6.dp))
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    CareSetting.entries.forEach { setting ->
                        FilterChip(
                            selected = state.careSetting == setting,
                            onClick = { onSelectSetting(setting) },
                            label = { Text(text = setting.shortLabel) },
                            modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(6.dp))
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = state.careSetting.fullLabel,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = state.careSetting.clinicalFocus,
                            style = MaterialTheme.typography.bodySmall
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedButton(
                            onClick = onGoToRecommendedScales,
                            modifier = Modifier
                                .fillMaxWidth()
                                .defaultMinSize(minHeight = 48.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Tune,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Ver escalas sugeridas para ${state.careSetting.shortLabel}")
                        }
                    }
                }
            }
        }

        item(key = "result_card") {
            ResultCard(
                result = state.result,
                onCopySummary = onCopySummary
            )
        }

        if (state.evaluatedScaleSummaries.isNotEmpty()) {
            item(key = "multidimensional_status") {
                val alertCount = state.totalAlertCount
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = if (alertCount > 0) {
                            MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.7f)
                        } else {
                            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f)
                        }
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
                                text = "Escalas complementarias: ${state.evaluatedScaleSummaries.size} evaluadas",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (alertCount > 0) {
                                    "$alertCount alerta(s) clínica(s) activa(s)."
                                } else {
                                    "Sin alertas en escalas complementarias."
                                },
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        OutlinedButton(
                            onClick = onGoToSummary,
                            modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                        ) {
                            Text("Ver resumen")
                        }
                    }
                }
            }
        }

        item(key = "criteria_heading") {
            Text(
                text = "Criterios pronósticos (${state.selectedCriteria.size}/${ProfundCriterion.entries.size} activos)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(top = 4.dp)
                    .semantics { heading() }
            )
        }

        items(ProfundCriterion.entries, key = { it.name }) { criterion ->
            CriterionItemCard(
                criterion = criterion,
                checked = criterion in state.selectedCriteria,
                computedBarthelScore = state.appliedBarthelScore,
                onToggle = { onToggleCriterion(criterion) },
                onShowHelp = { onShowHelp(criterion) },
                onOpenBarthelCalculator = if (criterion == ProfundCriterion.BARTHEL_UNDER_60) {
                    onOpenBarthel
                } else {
                    null
                }
            )
        }

        item(key = "disclaimer_footer") {
            Text(
                text = "Aviso clínico: el Índice PROFUND orienta la estimación pronóstica en pacientes pluripatológicos y complementa, pero nunca reemplaza, el juicio clínico individualizado ni la toma de decisiones compartidas.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }
    }
}

@Composable
private fun PluripathologyBannerCard(
    assessment: PluripathologyAssessment?,
    onOpenFilter: () -> Unit,
    modifier: Modifier = Modifier
) {
    val (title, subtitle, icon, actionLabel) = when {
        assessment == null -> Quadruple(
            "Filtro previo opcional: Pluripatología (A–H)",
            "Verifica si el paciente cumple 2 o más categorías de Ollero-Baturone antes de calcular el PROFUND.",
            Icons.AutoMirrored.Rounded.FactCheck,
            "Verificar"
        )
        assessment.meetsCriteria -> Quadruple(
            "Cumple criterio de pluripatológico",
            "${assessment.categoryCount} categorías positivas (${assessment.formattedCodes}). Población validada para PROFUND.",
            Icons.Rounded.CheckCircle,
            "Editar"
        )
        else -> Quadruple(
            "No cumple criterio de pluripatológico",
            "${assessment.categoryCount} categoría marcada (requiere 2 o más). Interpreta el puntaje PROFUND con cautela.",
            Icons.Rounded.Warning,
            "Editar"
        )
    }

    val containerColor = when {
        assessment == null -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)
        assessment.meetsCriteria -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f)
        else -> MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.7f)
    }
    val contentColor = when {
        assessment == null -> MaterialTheme.colorScheme.onSurfaceVariant
        assessment.meetsCriteria -> MaterialTheme.colorScheme.onPrimaryContainer
        else -> MaterialTheme.colorScheme.onErrorContainer
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = containerColor,
            contentColor = contentColor
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedButton(
                onClick = onOpenFilter,
                modifier = Modifier
                    .fillMaxWidth()
                    .defaultMinSize(minHeight = 48.dp)
            ) {
                Text(text = "$actionLabel categorías A–H")
            }
        }
    }
}

private data class Quadruple<A, B, C, D>(
    val first: A,
    val second: B,
    val third: C,
    val fourth: D
)
