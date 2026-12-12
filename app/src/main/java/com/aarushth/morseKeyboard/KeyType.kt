package com.aarushth.morseKeyboard

import androidx.compose.ui.graphics.vector.ImageVector

sealed interface KeyType {
    data class KeyIcon(
        val icon: ImageVector,
    ) : KeyType

    data class KeyText (
        val value: String,
    ) : KeyType
}