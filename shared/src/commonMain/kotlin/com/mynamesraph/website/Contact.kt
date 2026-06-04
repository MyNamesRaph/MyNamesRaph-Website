package com.mynamesraph.website

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.foundation.clickable
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mynamesraph.website.widgets.AnimatedText
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun Contact() {

    var animationProgress by remember { mutableStateOf(0) }
    val uriHandler = LocalUriHandler.current

    Column {
        AnimatedText(
            text = """

***********
* Contact *
***********
""",
            color = MaterialTheme.colorScheme.primaryContainer,
            modifier = Modifier.padding(start = 10.dp),
            fontSize = 25.sp,
            lineHeight = 25.sp,
            onAnimationComplete = {animationProgress++},
            typingDelayInMs = 1L
        )
        AnimatedVisibility(animationProgress >= 1, enter = EnterTransition.None, exit = ExitTransition.None) {
            val interactionSource = remember { MutableInteractionSource()}
            val isHovered by interactionSource.collectIsHoveredAsState()
            AnimatedText(
                text = """
E-MAIL : raphrien@gmail.com""",
                color = if (isHovered) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.background,
                modifier = Modifier.padding(start = 10.dp).clickable(interactionSource = remember { MutableInteractionSource()}, indication = null) {
                    uriHandler.openUri("mailto:raphrien@gmail.com")
                }.hoverable(interactionSource),
                fontSize = 25.sp,
                lineHeight = 25.sp,
                onAnimationComplete = {animationProgress++},
                typingDelayInMs = 1L,
                style = MaterialTheme.typography.bodyLarge.copy(background = if (isHovered) MaterialTheme.colorScheme.background else MaterialTheme.colorScheme.primaryContainer)
            )
        }
        AnimatedVisibility(animationProgress >= 2, enter = EnterTransition.None, exit = ExitTransition.None) {
            val interactionSource = remember { MutableInteractionSource()}
            val isHovered by interactionSource.collectIsHoveredAsState()
            AnimatedText(
                text = """
GITHUB : https://github.com/MyNamesRaph""",
                color = if (isHovered) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.background,
                modifier = Modifier.padding(start = 10.dp).clickable(interactionSource = remember { MutableInteractionSource()}, indication = null) {
                    uriHandler.openUri("https://github.com/MyNamesRaph")
                }.hoverable(interactionSource),
                fontSize = 25.sp,
                lineHeight = 25.sp,
                onAnimationComplete = {animationProgress++},
                typingDelayInMs = 1L,
                style = MaterialTheme.typography.bodyLarge.copy(background = if (isHovered) MaterialTheme.colorScheme.background else MaterialTheme.colorScheme.primaryContainer)
            )
        }
        AnimatedVisibility(animationProgress >= 3, enter = EnterTransition.None, exit = ExitTransition.None) {
            val interactionSource = remember { MutableInteractionSource()}
            val isHovered by interactionSource.collectIsHoveredAsState()
            AnimatedText(
                text = """
LINKEDIN : https://www.linkedin.com/in/raphaël-nadeau-a45aab197/""",
                color = if (isHovered) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.background,
                modifier = Modifier.padding(start = 10.dp).clickable(interactionSource = remember { MutableInteractionSource()}, indication = null) {
                    uriHandler.openUri("https://www.linkedin.com/in/raphaël-nadeau-a45aab197/")
                }.hoverable(interactionSource),
                fontSize = 25.sp,
                lineHeight = 25.sp,
                onAnimationComplete = {animationProgress++},
                typingDelayInMs = 1L,
                style = MaterialTheme.typography.bodyLarge.copy(background = if (isHovered) MaterialTheme.colorScheme.background else MaterialTheme.colorScheme.primaryContainer)
            )
        }
    }

}