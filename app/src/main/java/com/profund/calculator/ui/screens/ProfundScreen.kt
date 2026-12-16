package com.profund.calculator.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.FactCheck
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.profund.calculator.domain.CareSetting
import com.profund.calculator.domain.PluripathologyAssessment
import com.profund.calculator.domain.ProfundCriterion
import com.profund.calculator.domain.ProfundEvidence
import com.profund.calculator.domain.RiskLevel
import com.profund.calculator.ui.ProfundViewModel
import com.profund.calculator.ui.components.BarthelSheet
import com.profund.calculator.ui.components.CriterionItemCard
import com.profund.calculator.ui.components.PluripathologySheet
import com.profund.calculator.ui.components.ResultCard
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfundScreen(
    viewModel: ProfundViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Índice PROFUND",
                        fontWeight = FontWeight.Bold
                    )
                },
                actions = {
                    IconButton(
                        onClick = { viewModel.openEvidenceDialog() },
                        modifier = Modifier.defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.MenuBook,
                            contentDescription = "Evidencia científica y aviso clínico"
                        )
                    }
                    IconButton(
                        onClick = {
                            viewModel.resetAll()
                            coroutineScope.launch {
                                snackbarHostState.showSnackbar("Formulario reiniciado")
                            }
                        },
                        modifier = Modifier.defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Refresh,
                            contentDescription = "Reiniciar calculadora"
                        )
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item(key = "pluripathology_banner") {
                PluripathologyBannerCard(
                    assessment = state.appliedPluripathology,
                    onOpenFilter = { viewModel.openPluripathologySheet() }
                )
            }

            item(key = "setting_selector") {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Ámbito asistencial",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.semantics { heading() }
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    SingleChoiceSegmentedButtonRow(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        CareSetting.entries.forEachIndexed { index, setting ->
                            SegmentedButton(
                                selected = state.careSetting == setting,
                                onClick = { viewModel.selectSetting(setting) },
                                shape = SegmentedButtonDefaults.itemShape(
                                    index = index,
                                    count = CareSetting.entries.size
                                ),
                                modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                            ) {
                                Text(
                                    text = setting.shortLabel,
                                    maxLines = 2,
                                    softWrap = true,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }
            }

            item(key = "result_card") {
                ResultCard(
                    result = state.result,
                    onCopySummary = {
                        val summary = viewModel.buildAnonymousSummary()
                        copyTextToClipboard(
                            context = context,
                            label = "Resumen Índice PROFUND",
                            text = summary
                        )
                        coroutineScope.launch {
                            snackbarHostState.showSnackbar("Resumen anónimo copiado al portapapeles")
                        }
                    }
                )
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
                    onToggle = { viewModel.toggleCriterion(criterion) },
                    onShowHelp = { viewModel.openHelp(criterion) },
                    onOpenBarthelCalculator = if (criterion == ProfundCriterion.BARTHEL_UNDER_60) {
                        { viewModel.openBarthelSheet() }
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

    state.activeHelpCriterion?.let { criterion ->
        AlertDialog(
            onDismissRequest = { viewModel.dismissHelp() },
            title = { Text(text = "${criterion.title} (+${criterion.points} pts)") },
            text = { Text(text = criterion.clinicalDefinition) },
            confirmButton = {
                TextButton(onClick = { viewModel.dismissHelp() }) {
                    Text("Entendido")
                }
            }
        )
    }

    if (state.showEvidenceDialog) {
        AlertDialog(
            onDismissRequest = { viewModel.dismissEvidenceDialog() },
            title = { Text("Evidencia científica y privacidad") },
            text = {
                Column(
                    modifier = Modifier.verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "Estratificación de riesgo (Bernabeu-Wittel et al., 2011):",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    RiskLevel.entries.forEach { level ->
                        Text(
                            text = "• ${level.label} (${level.scoreRangeLabel}): " +
                                "1 año alta ${level.hospitalOneYearMortality} · " +
                                "2 años AP ${level.primaryCareTwoYearMortality}",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }

                    ProfundEvidence.references.forEach { reference ->
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = reference.title,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = reference.citation,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }

                    Text(
                        text = "Privacidad por diseño: funciona 100% sin conexión (sin permiso INTERNET) y no recopila ni almacena datos personales del paciente.",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Medium
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = { viewModel.dismissEvidenceDialog() }) {
                    Text("Cerrar")
                }
            }
        )
    }

    if (state.showBarthelSheet) {
        BarthelSheet(
            selections = state.barthelSelections,
            onSelectOption = { activity, points ->
                viewModel.updateBarthelActivity(activity, points)
            },
            onReset = { viewModel.resetBarthel() },
            onApply = { viewModel.applyBarthelToProfund() },
            onDismiss = { viewModel.dismissBarthelSheet() }
        )
    }

    if (state.showPluripathologySheet) {
        PluripathologySheet(
            selectedCategories = state.draftPluripathologyCategories,
            onToggleCategory = { category ->
                viewModel.togglePluripathologyCategory(category)
            },
            onApply = { viewModel.applyPluripathologyAssessment() },
            onClear = { viewModel.clearPluripathologyAssessment() },
            onDismiss = { viewModel.dismissPluripathologySheet() }
        )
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
            Icons.Rounded.FactCheck,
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

private fun copyTextToClipboard(context: Context, label: String, text: String) {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    clipboard.setPrimaryClip(ClipData.newPlainText(label, text))
}
