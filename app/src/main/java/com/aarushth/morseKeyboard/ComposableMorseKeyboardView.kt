package com.aarushth.morseKeyboard

import android.content.Context
import android.os.Build
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.AbstractComposeView
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aarushth.morseKeyboard.ui.Theme
import com.aarushth.morseKeyboard.ui.backspace
import com.aarushth.morseKeyboard.ui.space_bar

class ComposableMorseKeyboardView(context: Context) : AbstractComposeView(context) {
    @Composable
    override fun Content() {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(color = Theme.bg),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            content = {
                Spacer(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp)
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    content = {
                        Key(
                            textStyle = TextStyle(fontSize = 50.sp),
                            keyItem = KeyItem(
                                action = KeyAction.CommitText("•"),
                                keyType = KeyType.KeyText("•")
                            ),
                            modifier = Modifier
                                .width(150.dp),
                        )
                        Key(
                            textStyle = TextStyle(fontSize = 50.sp),
                            keyItem = KeyItem(
                                action = KeyAction.CommitText("–"),
                                keyType = KeyType.KeyText("–")
                            ),
                            modifier = Modifier
                                .width(150.dp)
                        )
                    }
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .padding(horizontal = 5.dp),
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                    content = {
                        Key(
                            keyItem = KeyItem(
                                action = KeyAction.CommitText(" / "),
                                keyType = KeyType.KeyText("/")
                            ),
                            modifier = Modifier
                                .width(50.dp)
                        )
                        Key(
                            keyItem = KeyItem(
                                action = KeyAction.CommitText(" "),
                                keyType = KeyType.KeyIcon(space_bar)
                            ),
                            modifier = Modifier
                                .weight(1f)
                        )
                        Key(
                            keyItem = KeyItem(
                                action = KeyAction.Delete,
                                keyType = KeyType.KeyIcon(backspace),
                            ),
                            modifier = Modifier
                                .width(50.dp)
                        )
                    },
                )
                Spacer(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.VANILLA_ICE_CREAM) 60.dp else 10.dp)
                )
            },
        )
    }
}