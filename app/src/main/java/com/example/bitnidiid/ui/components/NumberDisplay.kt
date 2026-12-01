package com.example.bitnidiid.ui.components

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bitnidiid.logic.formatBinary
import com.example.bitnidiid.logic.formatHex
import com.example.bitnidiid.ui.theme.BitMono

@Composable
fun NumberDisplay(value: Int, onEdit: () -> Unit) {
    val colors = MaterialTheme.colorScheme
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = colors.surface)
    ) {
        Column(
            Modifier.fillMaxWidth().padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "SIGNED INT · 32",
                    style = MaterialTheme.typography.labelMedium,
                    color = colors.onSurfaceVariant
                )
                Spacer(Modifier.weight(1f))
                Text(
                    "Ввести число",
                    Modifier.clickable(onClick = onEdit).padding(5.dp),
                    color = colors.primary,
                    style = MaterialTheme.typography.labelMedium
                )
            }
            NumberLine("DEC", value.toString(), 26)
            NumberLine("HEX", formatHex(value), 18)
            NumberLine("BIN", formatBinary(value), 12)
        }
    }
}

@Suppress("DEPRECATION")
@Composable
private fun NumberLine(label: String, value: String, size: Int) {
    val clipboard = LocalClipboardManager.current
    val context = LocalContext.current
    val colors = MaterialTheme.colorScheme
    Row(Modifier.fillMaxWidth().clickable {
        clipboard.setText(AnnotatedString(value))
        val message = label + " скопировано"
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
    }.padding(vertical = 2.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(
            label,
            Modifier.width(38.dp),
            color = colors.onSurfaceVariant,
            style = MaterialTheme.typography.labelMedium
        )
        Text(
            value,
            modifier = Modifier.weight(1f),
            color = if (label == "DEC") colors.primary else colors.onSurface,
            fontSize = size.sp,
            lineHeight = (size + 3).sp,
            fontWeight = FontWeight.Bold,
            fontFamily = BitMono
        )
    }
}
