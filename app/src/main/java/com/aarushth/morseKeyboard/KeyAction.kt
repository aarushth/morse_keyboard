package com.aarushth.morseKeyboard

sealed interface KeyAction {
    data class CommitText(
        val text: String
    ) : KeyAction

    data object Delete : KeyAction
}