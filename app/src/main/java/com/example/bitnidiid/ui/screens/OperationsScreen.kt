package com.example.bitnidiid.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bitnidiid.logic.BitOperation
import com.example.bitnidiid.logic.applyOperation
import com.example.bitnidiid.logic.formatHex
import com.example.bitnidiid.logic.toggleBit
import com.example.bitnidiid.ui.components.BitGrid
import com.example.bitnidiid.ui.theme.BitMono

@Composable
fun OperationsScreen(
    a: Int,
    b: Int,
    operation: BitOperation,
    onAChange: (Int) -> Unit,
    onBChange: (Int) -> Unit,
    onOperationChange: (BitOperation) -> Unit
) {
    val result = applyOperation(a, b, operation)

    BoxWithConstraints(
        modifier = Modifier.fillMaxSize().padding(bottom = 4.dp)
    ) {
        // В горизонтальном режиме карточки располагаются рядом.
        val wide = maxWidth >= 480.dp && maxWidth > maxHeight

        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            OperationSelector(operation, onOperationChange)

            if (wide) {
                Row(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    RegisterCards(
                        a = a,
                        b = b,
                        result = result,
                        modifier = Modifier.weight(1f).fillMaxHeight(),
                        onAChange = onAChange,
                        onBChange = onBChange
                    )
                }
            } else {
                RegisterCards(
                    a = a,
                    b = b,
                    result = result,
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    onAChange = onAChange,
                    onBChange = onBChange
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun OperationSelector(
    operation: BitOperation,
    onOperationChange: (BitOperation) -> Unit
) {
    SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
        SegmentedButton(
            selected = operation == BitOperation.AND,
            onClick = { onOperationChange(BitOperation.AND) },
            shape = SegmentedButtonDefaults.itemShape(0, 3)
        ) {
            Text("AND", fontFamily = BitMono)
        }
        SegmentedButton(
            selected = operation == BitOperation.OR,
            onClick = { onOperationChange(BitOperation.OR) },
            shape = SegmentedButtonDefaults.itemShape(1, 3)
        ) {
            Text("OR", fontFamily = BitMono)
        }
        SegmentedButton(
            selected = operation == BitOperation.XOR,
            onClick = { onOperationChange(BitOperation.XOR) },
            shape = SegmentedButtonDefaults.itemShape(2, 3)
        ) {
            Text("XOR", fontFamily = BitMono)
        }
    }
}

// Один набор карточек для вертикального и горизонтального экрана.
@Composable
private fun RegisterCards(
    a: Int,
    b: Int,
    result: Int,
    modifier: Modifier,
    onAChange: (Int) -> Unit,
    onBChange: (Int) -> Unit
) {
    RegisterCard("A", a, modifier, onValueChange = onAChange)
    RegisterCard("B", b, modifier, onValueChange = onBChange)
    RegisterCard("Результат", result, modifier, isResult = true)
}

@Composable
private fun RegisterCard(
    name: String,
    value: Int,
    modifier: Modifier,
    isResult: Boolean = false,
    onValueChange: (Int) -> Unit = {}
) {
    val colors = MaterialTheme.colorScheme
    val accent = if (isResult) colors.tertiary else colors.primary
    val hexValue = formatHex(value)
    val numberText = value.toString() + " · " + hexValue

    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = colors.surface)
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(6.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = name,
                    color = accent,
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(Modifier.weight(1f))

                if (!isResult) {
                    Text(
                        text = "Сброс",
                        modifier = Modifier
                            .clickable { onValueChange(0) }
                            .padding(horizontal = 4.dp),
                        color = colors.onSurfaceVariant,
                        style = MaterialTheme.typography.labelMedium
                    )
                }
            }
            Text(
                text = numberText,
                fontFamily = BitMono,
                color = accent,
                fontSize = 11.sp,
                lineHeight = 12.sp
            )

            if (isResult) {
                BitGrid(
                    value = value,
                    isResult = true,
                    modifier = Modifier.weight(1f)
                )
            } else {
                BitGrid(
                    value = value,
                    onBitClick = { index ->
                        val newValue = toggleBit(value, index)
                        onValueChange(newValue)
                    },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}
