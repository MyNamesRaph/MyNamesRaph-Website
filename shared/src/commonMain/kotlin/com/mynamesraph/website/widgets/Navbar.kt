package com.mynamesraph.website.widgets

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.foundation.Indication
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import de.cketti.codepoints.codePointCount
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalViewConfiguration
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.tooling.preview.Preview
import kotlinx.coroutines.delay

@Composable
@Preview
fun NavBar(
    items: List<NavItem> = listOf(NavItem("Item1"){}, NavItem("Item2"){}),
    vertical: Boolean = false,
    typingDelayInMs: Long = 50L,
    onAnimationComplete: () -> Unit = {},
) {
    var vertical = vertical

    val window = LocalWindowInfo.current
    val height = window.containerDpSize.height
    val width = window.containerDpSize.width

    if (height > width) vertical = true

    if (!vertical) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
            RenderButtons(items,onAnimationComplete, vertical, typingDelayInMs)
        }
    }
    else {
        Column(Modifier.fillMaxSize().safeContentPadding()) {
            RenderButtons(items,onAnimationComplete, vertical, typingDelayInMs)
        }
    }
}

@Composable
fun RenderButtons(items: List<NavItem>,onAnimationComplete: () -> Unit, vertical: Boolean,typingDelayInMs: Long) {

    var animationProgress by remember { mutableStateOf(0) }

    LaunchedEffect(animationProgress) {
        while (true) {
            if (animationProgress >= items.size) {
                break
            }
            delay(typingDelayInMs)
        }
        onAnimationComplete()
    }
    for (item in items.withIndex()) {
        Column(Modifier.width((item.value.name.codePointCount() * 25).dp).padding(start = if (vertical) 10.dp else 0.dp)){
            if (vertical) {
                Text("", fontSize = 25.sp)
            }
            AnimatedVisibility(animationProgress >= item.index, enter = EnterTransition.None, exit = ExitTransition.None) {
                val interactionSource = remember { MutableInteractionSource()}

                val isHovered by interactionSource.collectIsHoveredAsState()
                AnimatedText(
                    text = item.value.name,
                    color = if (isHovered) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.background,
                    fontSize = 25.sp,
                    lineHeight = 25.sp,
                    onAnimationComplete = {animationProgress++},
                    style = MaterialTheme.typography.bodyLarge.copy(background = if (isHovered) MaterialTheme.colorScheme.background else MaterialTheme.colorScheme.primaryContainer),
                    modifier = Modifier.clickable(interactionSource = remember { MutableInteractionSource()}, indication = null) {
                        item.value.onClick()
                    }.hoverable(interactionSource),
                    typingDelayInMs = typingDelayInMs
                )
            }
        }
    }
}

data class NavItem(val name: String,val onClick: () -> Unit)