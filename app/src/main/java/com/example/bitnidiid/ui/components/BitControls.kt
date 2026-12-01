package com.example.bitnidiid.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bitnidiid.ui.theme.BitMono
import kotlin.random.Random

@Composable
fun BitControls(value: Int, onValueChange: (Int) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(
            "СДВИГ НА 1 БИТ",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            OutlinedButton(
                onClick = { onValueChange(value shl 1) },
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(4.dp)
            ) {
                Text("<<", fontFamily = BitMono, fontSize = 18.sp)
            }
            OutlinedButton(
                onClick = { onValueChange(value shr 1) },
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(4.dp)
            ) {
                Text(">>", fontFamily = BitMono, fontSize = 18.sp)
            }
            OutlinedButton(
                onClick = { onValueChange(value ushr 1) },
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(4.dp)
            ) {
                Text(">>>", fontFamily = BitMono, fontSize = 18.sp)
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            OutlinedButton(
                onClick = { onValueChange(0) },
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(4.dp)
            ) {
                Text("Сброс", fontSize = 12.sp)
            }
            OutlinedButton(
                onClick = { onValueChange(Random.nextInt()) },
                modifier = Modifier.weight(1.35f),
                contentPadding = PaddingValues(4.dp)
            ) {
                Text("Случайное", fontSize = 12.sp)
            }
            Button(
                onClick = { onValueChange(value.inv()) },
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(4.dp)
            ) {
                Text("NOT", fontFamily = BitMono)
            }
        }
    }
}

@Composable
fun NumberInputDialog(value: Int, onDismiss: () -> Unit, onConfirm: (Int) -> Unit) {
    var input by rememberSaveable { mutableStateOf(value.toString()) }
    val number = input.toIntOrNull()
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Ввести число") },
        text = {
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                singleLine = true,
                label = { Text("DEC") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                isError = number == null && input.isNotEmpty() && input != "-",
                supportingText = { Text("От -2147483648 до 2147483647") }
            )
        },
        confirmButton = {
            TextButton(
                enabled = number != null,
                onClick = {
                    if (number != null) {
                        onConfirm(number)
                    }
                }
            ) {
                Text("Применить")
            }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Отмена") } }
    )
}
