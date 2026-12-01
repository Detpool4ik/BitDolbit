package com.example.bitnidiid.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bitnidiid.logic.readBit
import com.example.bitnidiid.ui.theme.BitMono

@Composable
fun BitGrid(
    value: Int,
    onBitClick: ((Int) -> Unit)? = null,
    isResult: Boolean = false,
    modifier: Modifier = Modifier
) {
    val colors = MaterialTheme.colorScheme
    val activeColor = if (isResult) colors.tertiary else colors.primary
    val activeText = if (isResult) colors.onTertiary else colors.onPrimary
    BoxWithConstraints(modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
        // Подбираем размер квадрата одновременно по ширине и высоте.
        val gap = 3.dp
        val cellWidth = (maxWidth - gap * 7) / 8
        val cellHeight = (maxHeight - gap * 3) / 4
        val cell = minOf(cellWidth, cellHeight).coerceAtLeast(0.dp)
        val showIndex = cell >= 32.dp
        val digitSize = (cell.value * 0.53f).coerceIn(8f, 20f).sp
        Column(verticalArrangement = Arrangement.spacedBy(gap)) {
            for (row in 0..3) {
                Row(horizontalArrangement = Arrangement.spacedBy(gap)) {
                    for (column in 0..7) {
                        val index = 31 - row * 8 - column
                        val bit = readBit(value, index)
                        val description = "Бит " + index.toString() + ": " + bit.toString()
                        val shape = RoundedCornerShape(5.dp)
                        val backgroundColor = if (bit == 1) activeColor else colors.surfaceVariant
                        val borderColor = if (index == 31 || isResult) {
                            activeColor
                        } else {
                            colors.outlineVariant
                        }
                        val clickModifier = if (onBitClick != null) {
                            Modifier.clickable(
                                interactionSource = null,
                                indication = null,
                                role = Role.Button
                            ) {
                                onBitClick(index)
                            }
                        } else {
                            Modifier
                        }
                        Box(
                            Modifier
                                .size(cell)
                                .clip(shape)
                                .background(backgroundColor)
                                .border(1.dp, borderColor, shape)
                                .then(clickModifier)
                                .semantics { contentDescription = description },
                            contentAlignment = Alignment.Center
                        ) {
                            val textColor = if (bit == 1) activeText else colors.onSurfaceVariant
                            if (showIndex) {
                                Text(
                                    index.toString(),
                                    modifier = Modifier
                                        .align(Alignment.TopStart)
                                        .padding(start = 3.dp, top = 1.dp),
                                    fontFamily = BitMono,
                                    fontSize = 8.sp,
                                    lineHeight = 8.sp,
                                    color = textColor
                                )
                            }
                            Text(
                                bit.toString(),
                                modifier = Modifier.offset(y = if (showIndex) 3.dp else 0.dp),
                                fontFamily = BitMono,
                                fontSize = digitSize,
                                lineHeight = digitSize,
                                color = textColor
                            )
                        }
                    }
                }
            }
        }
    }
}
