package com.profund.calculator.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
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
import com.profund.calculator.domain.ScaleDimension
import com.profund.calculator.domain.ScaleId
import com.profund.calculator.domain.ScaleStatusSummary
import com.profund.calculator.ui.ProfundUiState

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ScalesCatalogScreen(
    state: ProfundUiState,
    onSelectDimension: (ScaleDimension?) -> Unit,
    onToggleOnlyRecommended: () -> Unit,
    onOpenScale: (ScaleId) -> Unit,
    onOpenPluripathology: () -> Unit,
    modifier: Modifier = Modifier
) {
    val visibleScales = ScaleId.entries.filter { scale ->
        val matchesDim = state.selectedDimensionFilter == null || scale.dimension == state.selectedDimensionFilter
        val matchesSetting = !state.onlyRecommendedForSetting || state.careSetting in scale.recommendedSettings
        matchesDim && matchesSetting
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item(key = "catalog_header") {
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Valoración Multidimensional",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.semantics { heading() }
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Escenario activo: ${state.careSetting.fullLabel}. ${state.careSetting.clinicalFocus}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        item(key = "catalog_filters") {
            Column(modifier = Modifier.fillMaxWidth()) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    FilterChip(
                        selected = state.onlyRecommendedForSetting,
                        onClick = onToggleOnlyRecommended,
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Rounded.Tune,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        },
                        label = { Text("Sugeridas en ${state.careSetting.shortLabel}") },
                        modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                    )
                    FilterChip(
                        selected = state.selectedDimensionFilter == null,
                        onClick = { onSelectDimension(null) },
                        label = { Text("Todas (${ScaleId.entries.size})") },
                        modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                    )
                    ScaleDimension.entries.forEach { dim ->
                        FilterChip(
                            selected = state.selectedDimensionFilter == dim,
                            onClick = {
                                onSelectDimension(if (state.selectedDimensionFilter == dim) null else dim)
                            },
                            label = { Text(dim.shortLabel) },
                            modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                        )
                    }
                }
            }
        }

        item(key = "ollero_quick_card") {
            val assessment = state.appliedPluripathology
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f)
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Criterios de Ollero (Categorías A–H)",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = when {
                                assessment == null -> "Sin evaluar · Requiere ≥ 2 categorías clínicas"
                                assessment.meetsCriteria -> "Cumple (${assessment.categoryCount} categorías: ${assessment.formattedCodes})"
                                else -> "No cumple (${assessment.categoryCount} categoría marcada)"
                            },
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    OutlinedButton(
                        onClick = onOpenPluripathology,
                        modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                    ) {
                        Text(if (assessment == null) "Evaluar" else "Editar")
                    }
                }
            }
        }

        items(visibleScales, key = { it.name }) { scale ->
            ScaleCatalogCard(
                scale = scale,
                summary = state.summaryFor(scale),
                isRecommendedForCurrentSetting = state.careSetting in scale.recommendedSettings,
                onOpen = { onOpenScale(scale) }
            )
        }
    }
}

@Composable
private fun ScaleCatalogCard(
    scale: ScaleId,
    summary: ScaleStatusSummary?,
    isRecommendedForCurrentSetting: Boolean,
    onOpen: () -> Unit
) {
    val isAlert = summary?.isAlert == true
    val border = when {
        isAlert -> BorderStroke(1.5.dp, MaterialTheme.colorScheme.error)
        summary != null -> BorderStroke(1.2.dp, MaterialTheme.colorScheme.primary)
        else -> null
    }

    ElevatedCard(
        modifier = Modifier.fillMaxWidth()
    ) {
        Card(
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            border = border,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = scale.dimension.label,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.weight(1f)
                    )
                    if (isRecommendedForCurrentSetting) {
                        Text(
                            text = "Sugerida",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = scale.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = scale.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Corte de alerta: ${scale.alertRuleLabel}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                if (summary != null) {
                    Spacer(modifier = Modifier.height(8.dp))
                    AssistChip(
                        onClick = onOpen,
                        leadingIcon = {
                            Icon(
                                imageVector = if (summary.isAlert) Icons.Rounded.Warning else Icons.Rounded.CheckCircle,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        },
                        label = {
                            Text(
                                text = if (summary.isAlert) {
                                    "ALERTA · ${summary.scoreText} · ${summary.interpretation}"
                                } else {
                                    "${summary.scoreText} · ${summary.interpretation}"
                                }
                            )
                        },
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor = if (summary.isAlert) {
                                MaterialTheme.colorScheme.errorContainer
                            } else {
                                MaterialTheme.colorScheme.primaryContainer
                            },
                            labelColor = if (summary.isAlert) {
                                MaterialTheme.colorScheme.onErrorContainer
                            } else {
                                MaterialTheme.colorScheme.onPrimaryContainer
                            }
                        ),
                        modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))
                OutlinedButton(
                    onClick = onOpen,
                    modifier = Modifier
                        .fillMaxWidth()
                        .defaultMinSize(minHeight = 48.dp)
                ) {
                    Text(if (summary == null) "Evaluar escala" else "Modificar evaluación")
                }
            }
        }
    }
}
