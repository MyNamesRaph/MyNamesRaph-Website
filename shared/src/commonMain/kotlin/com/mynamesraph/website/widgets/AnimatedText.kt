package com.mynamesraph.website.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import kotlinx.coroutines.delay
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import de.cketti.codepoints.CodePoints
import de.cketti.codepoints.codePointAt
import de.cketti.codepoints.codePointCount

@Composable
@Preview
fun AnimatedText(
    text: String = "Animated Text",
    modifier: Modifier = Modifier,
    color: Color = Color.Unspecified,
    typingDelayInMs: Long = 50L,
    autoSize: TextAutoSize? = null,
    fontSize: TextUnit = TextUnit.Unspecified,
    fontStyle: FontStyle? = null,
    fontWeight: FontWeight? = null,
    fontFamily: FontFamily? = null,
    letterSpacing: TextUnit = TextUnit.Unspecified,
    textDecoration: TextDecoration? = null,
    textAlign: TextAlign? = null,
    lineHeight: TextUnit = TextUnit.Unspecified,
    overflow: TextOverflow = TextOverflow.Clip,
    softWrap: Boolean = true,
    maxLines: Int = Int.MAX_VALUE,
    minLines: Int = 1,
    onTextLayout: ((TextLayoutResult) -> Unit)? = null,
    style: TextStyle = LocalTextStyle.current,
    onAnimationComplete: () -> Unit = {},
) {

    var completed = false

    val currentText by rememberUpdatedState(text)

    var substringText by remember {mutableStateOf("")}

    var index by remember {mutableStateOf(0)}



    fun getSubstring(string: String, endIndex: Int): String {
        var sub = ""
        for (i in 0..endIndex) {
            sub += CodePoints.toString(string.codePointAt(i))
        }
        return sub
    }

    LaunchedEffect(true) {
        delay(typingDelayInMs)

        // Rewrites the whole string so the text can be updated while it's writing to the screen
        while (/*index < text.codePointCount()*/ true) {
            if (index >= currentText.codePointCount()) {
                index = currentText.codePointCount()-1
                onAnimationComplete()
                completed = true
            }
            substringText = getSubstring(currentText,index)
            if (!completed) {
                index ++
            }
            delay(typingDelayInMs)
        }
    }

    Text(
        substringText,
        modifier,
        color,
        autoSize,
        fontSize,
        fontStyle,
        fontWeight,
        fontFamily,
        letterSpacing,
        textDecoration,
        textAlign,
        lineHeight,
        overflow,
        softWrap,
        maxLines,
        minLines,
        onTextLayout,
        style
    )
}