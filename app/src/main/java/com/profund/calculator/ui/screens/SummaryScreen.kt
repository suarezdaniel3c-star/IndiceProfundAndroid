package com.profund.calculator.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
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
import com.profund.calculator.domain.ScaleId
import com.profund.calculator.ui.ProfundUiState
import com.profund.calculator.ui.components.JointMorbimortalityCard

@Composable
fun SummaryScreen(
    state: ProfundUiState,
    onOpenScale: (ScaleId) -> Unit,
    onCopyFullSummary: () -> Unit,
    onResetAll: () -> Unit,
    modifier: Modifier = Modifier
) {
    val profundResult = state.result
    val evaluated = state.evaluatedScaleSummaries
    val alerts = buildList {
        if (profundResult.isHighRiskAlert) {
            add("Índice PROFUND: ${profundResult.totalScore}/30 pts (${profundResult.riskLevel.label})")
        }
        evaluated.filter { it.isAlert }.forEach {
            add("${it.scaleId.title}: ${it.scoreText} — ${it.interpretation}")
        }
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item(key = "summary_header") {
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Resumen Multidimensional",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.semantics { heading() }
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Momento evaluado: ${state.careSetting.fullLabel}. Escalas completadas: ${evaluated.size + 1} (PROFUND + ${evaluated.size} complementarias).",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        item(key = "alerts_card") {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = if (alerts.isEmpty()) {
                        MaterialTheme.colorScheme.primaryContainer
                    } else {
                        MaterialTheme.colorScheme.errorContainer
                    },
                    contentColor = if (alerts.isEmpty()) {
                        MaterialTheme.colorScheme.onPrimaryContainer
                    } else {
                        MaterialTheme.colorScheme.onErrorContainer
                    }
                ),
                border = BorderStroke(
                    1.5.dp,
                    if (alerts.isEmpty()) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = if (alerts.isEmpty()) Icons.Rounded.CheckCircle else Icons.Rounded.Warning,
                            contentDescription = null,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (alerts.isEmpty()) {
                                "Sin alertas clínicas activas"
                            } else {
                                "Alertas clínicas activas (${alerts.size})"
                            },
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    if (alerts.isEmpty()) {
                        Text(
                            text = "Ninguna de las escalas evaluadas hasta el momento supera el punto de corte de alerta.",
                            style = MaterialTheme.typography.bodySmall
                        )
                    } else {
                        alerts.forEach { alertText ->
                            Text(
                                text = "• $alertText",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Medium,
                                modifier = Modifier.padding(vertical = 2.dp)
                            )
                        }
                    }
                }
            }
        }

        item(key = "joint_morbimortality_card") {
            JointMorbimortalityCard(jointResult = state.jointMorbimortality)
        }

        item(key = "actions_row") {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = onCopyFullSummary,
                    modifier = Modifier
                        .fillMaxWidth()
                        .defaultMinSize(minHeight = 48.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.ContentCopy,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Copiar historia clínica multidimensional anónima")
                }

                OutlinedButton(
                    onClick = onResetAll,
                    modifier = Modifier
                        .fillMaxWidth()
                        .defaultMinSize(minHeight = 48.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.DeleteSweep,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Reiniciar toda la valoración")
                }
            }
        }

        item(key = "table_heading") {
            Text(
                text = "Tablero por dimensión y puntos de corte",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(top = 4.dp)
                    .semantics { heading() }
            )
        }

        item(key = "profund_summary_row") {
            SummaryScaleRow(
                dimension = "Pronóstico vital",
                title = "Índice PROFUND",
                resultText = "${profundResult.totalScore}/30 pts · ${profundResult.riskLevel.label}",
                cutoffText = "≥ 7 pts (riesgo intermedio–alto / alto)",
                isAlert = profundResult.isHighRiskAlert,
                isEvaluated = true,
                onClick = null
            )
        }

        items(ScaleId.entries, key = { it.name }) { scale ->
            val summary = state.summaryFor(scale)
            SummaryScaleRow(
                dimension = scale.dimension.shortLabel,
                title = scale.title,
                resultText = summary?.let { "${it.scoreText} · ${it.interpretation}" } ?: "Pendiente de evaluar",
                cutoffText = scale.alertRuleLabel,
                isAlert = summary?.isAlert == true,
                isEvaluated = summary != null,
                onClick = { onOpenScale(scale) }
            )
        }
    }
}

@Composable
private fun SummaryScaleRow(
    dimension: String,
    title: String,
    resultText: String,
    cutoffText: String,
    isAlert: Boolean,
    isEvaluated: Boolean,
    onClick: (() -> Unit)?
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = when {
                isAlert -> MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.55f)
                isEvaluated -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
            }
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "$dimension · $title",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Icon(
                    imageVector = when {
                        isAlert -> Icons.Rounded.Warning
                        isEvaluated -> Icons.Rounded.CheckCircle
                        else -> Icons.Rounded.Info
                    },
                    contentDescription = if (isAlert) "Alerta" else if (isEvaluated) "Evaluado" else "Pendiente",
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = resultText,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = if (isEvaluated) FontWeight.SemiBold else FontWeight.Normal
            )
            HorizontalDivider(modifier = Modifier.padding(vertical = 6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Alerta: $cutoffText",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f)
                )
                if (onClick != null) {
                    OutlinedButton(
                        onClick = onClick,
                        modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                    ) {
                        Text(if (isEvaluated) "Editar" else "Evaluar")
                    }
                }
            }
        }
    }
}
