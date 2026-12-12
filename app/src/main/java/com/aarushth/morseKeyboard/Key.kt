package com.aarushth.morseKeyboard


import android.view.HapticFeedbackConstants
import android.view.KeyEvent
import androidx.compose.foundation.border
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import com.aarushth.morseKeyboard.ui.Theme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancelChildren
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout
import kotlin.time.Duration.Companion.milliseconds

private const val MINUTE_IN_MILLISECONDS = 60000L
private const val REPEATABLE_ACTION_TIME_DELAY = 60L

@Composable
fun Key(
    keyItem: KeyItem,
    modifier: Modifier = Modifier,
    textStyle: TextStyle = TextStyle(),
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val context = LocalContext.current
    val ime = context as? MorseIME

    val coroutineScope = rememberCoroutineScope()
    val longClickPressed = remember { mutableStateOf(false) }

    val view = LocalView.current
    fun vibrate() {
        view.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP)
    }

    fun performKeyAction(
        action: KeyAction,
        ime: MorseIME? = null
    ) {
        when (action) {
            is KeyAction.CommitText -> {
                ime?.currentInputConnection?.commitText(
                    action.text, 1
                )
            }

            is KeyAction.Delete -> {
                val event = KeyEvent(KeyEvent.ACTION_DOWN, KeyEvent.KEYCODE_DEL)
                ime?.currentInputConnection?.sendKeyEvent(event)
            }
        }
        vibrate()
    }

    fun onLongClick() {
        longClickPressed.value = true
        coroutineScope.launch(Dispatchers.IO) {
            withTimeout(MINUTE_IN_MILLISECONDS.milliseconds) {
                while (true) {
                    performKeyAction(
                        action = keyItem.action,
                        ime = ime,
                    )
                    delay(
                        REPEATABLE_ACTION_TIME_DELAY.milliseconds
                    )
                }
            }
        }
    }
    LaunchedEffect(isPressed) {
        if (longClickPressed.value) {
            coroutineScope.coroutineContext.cancelChildren()
            longClickPressed.value = false
        }
    }

    val shape = RoundedCornerShape(5.dp)
    return Box(
        modifier = modifier
            .border(width = 2.dp, color = Theme.border, shape = shape)
            .clip(shape)
            .combinedClickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = {
                    performKeyAction(
                        action = keyItem.action,
                        ime = ime,
                    )
                },
                onLongClick = {
                    onLongClick()
                }
            )
            .fillMaxHeight(),
        contentAlignment = Alignment.Center,
        content = {
            when (val type = keyItem.keyType) {
                is KeyType.KeyText -> {
                    Text(
                        style = textStyle,
                        text = type.value,
                        color = Theme.textColor,
                    )
                }

                is KeyType.KeyIcon -> {
                    Icon(
                        imageVector = type.icon,
                        contentDescription = "Space Bar",
                        tint = Theme.textColor,
                    )
                }
            }
        }
    )
}