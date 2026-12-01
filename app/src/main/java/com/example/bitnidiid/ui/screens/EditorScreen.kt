package com.example.bitnidiid.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.bitnidiid.logic.toggleBit
import com.example.bitnidiid.ui.components.BitControls
import com.example.bitnidiid.ui.components.BitGrid
import com.example.bitnidiid.ui.components.NumberDisplay
import com.example.bitnidiid.ui.components.NumberInputDialog

@Composable
fun EditorScreen(value: Int, onValueChange: (Int) -> Unit) {
    var showInput by rememberSaveable { mutableStateOf(false) }
    BoxWithConstraints(Modifier.fillMaxSize().padding(bottom = 4.dp)) {
        val wide = maxWidth >= 480.dp && maxWidth > maxHeight
        if (wide) {
            Row(Modifier.fillMaxSize(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    NumberDisplay(value) { showInput = true }
                    BitControls(value, onValueChange)
                }
                EditorBits(value, onValueChange, Modifier.weight(1f).fillMaxHeight())
            }
        } else {
            Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                NumberDisplay(value) { showInput = true }
                EditorBits(value, onValueChange, Modifier.weight(1f).fillMaxWidth())
                BitControls(value, onValueChange)
            }
        }
    }
    if (showInput) NumberInputDialog(value, { showInput = false }) {
        onValueChange(it)
        showInput = false
    }
}

@Composable
private fun EditorBits(value: Int, onValueChange: (Int) -> Unit, modifier: Modifier) {
    val colors = MaterialTheme.colorScheme
    val activeBits = Integer.bitCount(value)
    val bitCountText = activeBits.toString() + " / 32"
    Card(
        modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = colors.surface)
    ) {
        Column(
            Modifier.fillMaxSize().padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "РЕГИСТР · 31 → 0",
                    style = MaterialTheme.typography.labelMedium,
                    color = colors.onSurfaceVariant
                )
                Spacer(Modifier.weight(1f))
                Text(
                    bitCountText,
                    color = colors.primary,
                    style = MaterialTheme.typography.labelMedium
                )
            }
            BitGrid(
                value,
                onBitClick = { onValueChange(toggleBit(value, it)) },
                modifier = Modifier.weight(1f)
            )
        }
    }
}
