package com.mynamesraph.website

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mynamesraph.website.theme.AppTheme
import com.mynamesraph.website.widgets.AnimatedText
import kotlin.time.Clock
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.intl.Locale
import androidx.compose.ui.text.toUpperCase
import androidx.compose.ui.unit.sp
import com.mynamesraph.website.widgets.NavBar
import com.mynamesraph.website.widgets.NavItem
import kotlinx.coroutines.delay
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime

@Composable
@Preview
fun App() {
    AppTheme(darkTheme = true) {
        var infoText by remember { mutableStateOf("")}
        var commandText by remember { mutableStateOf("")}

        LaunchedEffect(infoText) {
            while (true) {
                val now = Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault())
                infoText = """${now.dayOfWeek}, ${now.month} ${now.day.toString().padStart(2,'0')} ${now.year}, ${now.hour.toString().padStart(2,'0')}:${now.minute.toString().padStart(2,'0')}:${now.second.toString().padStart(2,'0')}.${now.nanosecond.toString().padStart(
                    9,'0')}
PLATFORM: ${getPlatform().name.uppercase()}

login: mynamesraph
password: ASecurePassword

Welcome!
"""
                delay(50)
            }
        }

        LaunchedEffect(commandText) {
            while (true) {
                delay(500)
                commandText = """
[mynamesraph@website] - $ █"""
                delay(500)
                commandText = """
[mynamesraph@website] - $  """
            }
        }


        CRTBox(
            xSize = 1f,
            ySize = 2.5f,
            modifier = Modifier
                .background(MaterialTheme.colorScheme.background)
        ) {
            Column(
                modifier = Modifier
                    .safeContentPadding()
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.Start,
            ) {

                var textAnimated by remember {mutableStateOf(false)}

                AnimatedText(
                    text = infoText,
                    color = MaterialTheme.colorScheme.primaryContainer,
                    modifier = Modifier.padding(start = 10.dp, top = 10.dp),
                    fontSize = 25.sp,
                    lineHeight = 25.sp,
                    onAnimationComplete = {
                        textAnimated = true
                    }
                )

                var nav by remember { mutableStateOf(-1) }

                AnimatedVisibility(textAnimated, enter = EnterTransition.None, exit = ExitTransition.None) {
                    val items = listOf(
                        NavItem("[Home]") { nav = 0 },
                        NavItem("[About]") { nav = 1 },
                        NavItem("[Contact]") { nav = 2 },
                        NavItem("[Projects]") { nav = 3 }
                    )
                    NavBar(items) { nav = 0 }
                }

                AnimatedVisibility(nav == 0, enter = EnterTransition.None, exit = ExitTransition.None) {
                    AnimatedText(
                        text = commandText,
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.padding(start = 10.dp),
                        fontSize = 25.sp,
                        lineHeight = 25.sp,
                        onAnimationComplete = {}
                    )
                }

                Text("", lineHeight = 25.sp)

                AnimatedVisibility(nav == 1, enter = EnterTransition.None, exit = ExitTransition.None) {
                    About()
                }
                AnimatedVisibility(nav == 2, enter = EnterTransition.None, exit = ExitTransition.None) {
                    Contact()
                }
                AnimatedVisibility(nav == 3, enter = EnterTransition.None, exit = ExitTransition.None) {
                    Projects()
                }

            }
        }
    }
}

