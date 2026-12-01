package com.example.bitnidiid.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.bitnidiid.logic.BitOperation
import com.example.bitnidiid.ui.screens.EditorScreen
import com.example.bitnidiid.ui.screens.OperationsScreen
import com.example.bitnidiid.ui.theme.BitTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BitNidIIDApp(systemBars: @Composable (Boolean) -> Unit) {
    var dark by rememberSaveable { mutableStateOf(true) }
    var operationsMode by rememberSaveable { mutableStateOf(false) }
    // Единственное числовое состояние редактора — Int. A использует это же значение.
    var value: Int by rememberSaveable { mutableStateOf(0) }
    var b: Int by rememberSaveable { mutableStateOf(0) }
    var operation by rememberSaveable { mutableStateOf(BitOperation.AND) }

    BitTheme(dark) {
        systemBars(dark)
        Scaffold(containerColor = MaterialTheme.colorScheme.background) { padding ->
            Box(
                Modifier.fillMaxSize().padding(padding).consumeWindowInsets(padding),
                contentAlignment = Alignment.TopCenter
            ) {
                BoxWithConstraints(
                    Modifier
                        .widthIn(max = 900.dp)
                        .fillMaxSize()
                        .padding(horizontal = 12.dp)
                ) {
                    val wide = maxWidth >= 480.dp && maxWidth > maxHeight
                    Column(Modifier.fillMaxSize()) {
                        if (wide) {
                            Row(
                                Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    "BitNidIID",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                ModeSelector(
                                    operationsMode,
                                    { operationsMode = it },
                                    Modifier.weight(1f)
                                )
                                TextButton(
                                    onClick = { dark = !dark }
                                ) {
                                    Text(if (dark) "Светлая" else "Тёмная")
                                }
                            }
                        } else {
                            Row(
                                Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(
                                        "BitNidIID",
                                        style = MaterialTheme.typography.titleLarge,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        "32-битная лаборатория",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Spacer(Modifier.weight(1f))
                                TextButton(
                                    onClick = { dark = !dark }
                                ) {
                                    Text(if (dark) "Светлая" else "Тёмная")
                                }
                            }
                            ModeSelector(
                                operationsMode,
                                { operationsMode = it },
                                Modifier.fillMaxWidth()
                            )
                        }
                        Spacer(Modifier.height(4.dp))
                        Box(Modifier.weight(1f).fillMaxWidth()) {
                            if (operationsMode) {
                                OperationsScreen(
                                    value,
                                    b,
                                    operation,
                                    { value = it },
                                    { b = it },
                                    { operation = it }
                                )
                            } else {
                                EditorScreen(value) { value = it }
                            }
                        }
                    }
                }
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ModeSelector(
    operationsMode: Boolean,
    onModeChange: (Boolean) -> Unit,
    modifier: Modifier
) {
    SingleChoiceSegmentedButtonRow(modifier) {
        SegmentedButton(
            selected = !operationsMode,
            onClick = { onModeChange(false) },
            shape = SegmentedButtonDefaults.itemShape(0, 2)
        ) {
            Text("Редактор")
        }
        SegmentedButton(
            selected = operationsMode,
            onClick = { onModeChange(true) },
            shape = SegmentedButtonDefaults.itemShape(1, 2)
        ) {
            Text("Операции A / B")
        }
    }
}
