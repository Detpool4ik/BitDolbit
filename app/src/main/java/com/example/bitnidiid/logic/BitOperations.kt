package com.example.bitnidiid.logic

import java.util.Locale

enum class BitOperation { AND, OR, XOR }

fun readBit(value: Int, index: Int): Int = (value shr index) and 1

fun toggleBit(value: Int, index: Int): Int = value xor (1 shl index)

fun formatHex(value: Int): String =
    "0x" + Integer.toHexString(value).uppercase(Locale.ROOT).padStart(8, '0')

fun formatBinary(value: Int): String =
    Integer.toBinaryString(value).padStart(32, '0').chunked(8).joinToString(" ")

fun applyOperation(a: Int, b: Int, operation: BitOperation): Int = when (operation) {
    BitOperation.AND -> a and b
    BitOperation.OR -> a or b
    BitOperation.XOR -> a xor b
}
