package com.mynamesraph.website

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mynamesraph.website.widgets.AnimatedText
import com.mynamesraph.website.widgets.NavBar
import com.mynamesraph.website.widgets.NavItem
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.tooling.preview.Preview
import com.mynamesraph.website.data.ModrinthSearch
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.http.HttpStatusCode
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

@Preview
@Composable
fun Projects() {
    Column (Modifier.fillMaxSize().safeContentPadding()){
        var showNavbar by remember { mutableStateOf(false) }
        AnimatedText(
            text = """

************
* Projects *
************

Most projects are open-source and available on my [GitHub]!
""",
            color = MaterialTheme.colorScheme.primaryContainer,
            modifier = Modifier.padding(start = 10.dp),
            fontSize = 25.sp,
            lineHeight = 25.sp,
            onAnimationComplete = {showNavbar = true},
            typingDelayInMs = 1L
        )

        AnimatedVisibility(showNavbar, enter = EnterTransition.None, exit = ExitTransition.None) {

            var nav by remember { mutableStateOf(0) }
            val projectTypes = listOf(
                NavItem("[Games]") {nav = 1},
                NavItem("[Mods/UGC]") {nav = 2},
                NavItem("[Web/Mobile]") {nav = 3},
                NavItem("[Other]") {nav = 4}
            )

            Column(Modifier.fillMaxSize().safeContentPadding()) {
                NavBar(projectTypes, typingDelayInMs = 1) {}

                AnimatedVisibility(nav == 1, enter = EnterTransition.None, exit = ExitTransition.None) {
                    Games()
                }
                AnimatedVisibility(nav == 2, enter = EnterTransition.None, exit = ExitTransition.None) {
                    Mods()
                }
                AnimatedVisibility(nav == 3, enter = EnterTransition.None, exit = ExitTransition.None) {
                    Web()
                }
                AnimatedVisibility(nav == 4, enter = EnterTransition.None, exit = ExitTransition.None) {
                    Other()
                }
            }
        }
    }
}

@Composable
fun Games() {
    val uriHandler = LocalUriHandler.current

    Column(Modifier.fillMaxSize().safeContentPadding()) {
        Text("", fontSize = 25.sp)

        var gameType by remember { mutableStateOf(0) }
        val projectTypes = listOf(
            NavItem("[Unity]") { gameType = 1},
            NavItem("[Godot]") { gameType = 2},
            NavItem("[Other]") { gameType = 3}
        )

        NavBar(projectTypes, typingDelayInMs = 1) {}

        // UNITY
        AnimatedVisibility(gameType == 1, enter = EnterTransition.None, exit = ExitTransition.None) {

            Column(Modifier.fillMaxSize().safeContentPadding()) {
                AnimatedText(
                    text = """
More Unity Projects are available in the [Projects>Mods/UGC] section, Unity tooling is also
available in the [Projects>Other] section.""",
                    color = MaterialTheme.colorScheme.primaryContainer,
                    modifier = Modifier.padding(start = 10.dp),
                    fontSize = 25.sp,
                    lineHeight = 25.sp,
                    onAnimationComplete = {},
                    typingDelayInMs = 1L
                )


                var game by remember { mutableStateOf(0) }
                val games = listOf(
                    NavItem("[Alteria (Source-Only)]") {uriHandler.openUri("https://github.com/MyNamesRaph/Alteria")},
                    NavItem("[Send-Box (Source-Only)]") {uriHandler.openUri("https://github.com/MyNamesRaph/Send-Box")},
                    NavItem("[SteamVRShooter (Windows Only)]") {uriHandler.openUri("https://github.com/MyNamesRaph/SteamVRShooter/releases/tag/Release")},
                    NavItem("[OpenXrBootlegCraft (Meta Quest Only)]") {uriHandler.openUri("https://github.com/ThisOrgHasADumbName/OpenXrBootlegCraft/releases/tag/1.0.1")},
                    NavItem("[Go! Monster Pocket | Augmented Reality Demo (Android Only)]") {uriHandler.openUri("https://github.com/MyNamesRaph/GoMonsterPocket/releases/tag/Release")}
                )

                VerticalList(games)

            }

        }
        // GODOT
        AnimatedVisibility(gameType == 2, enter = EnterTransition.None, exit = ExitTransition.None) {
            val games = listOf(
                NavItem("[Asteroos (Windows Only)]") {uriHandler.openUri("https://github.com/MyNamesRaph/Asteroos/releases/tag/v1.0")},
                NavItem("[Platformer Game (Source Only)]") {uriHandler.openUri("https://github.com/MyNamesRaph/platform")}
            )

            VerticalList(games)
        }
        // OTHER
        AnimatedVisibility(gameType == 3, enter = EnterTransition.None, exit = ExitTransition.None) {
            val games = listOf(
                NavItem("[ProjektP (Rust/Tauri) (Windows Only)]") {uriHandler.openUri("https://github.com/MyNamesRaph/Asteroos/releases/tag/v1.0")},
            )
            VerticalList(games)
        }
    }

}

@Composable
fun VerticalList(items: List<NavItem>) {
    Column(Modifier.fillMaxSize().safeContentPadding()) {
        Text("", fontSize = 25.sp)

        var game by remember { mutableStateOf(0) }
        NavBar(items,true, typingDelayInMs = 1) {}
    }
}

@Composable
fun Mods() {
    val client = HttpClient {
        install(ContentNegotiation) {
            json(Json)
        }
    }
    val uriHandler = LocalUriHandler.current

    Column(Modifier.fillMaxSize().safeContentPadding()) {
        Text("", fontSize = 25.sp)
        Text("", fontSize = 25.sp)

        var gameType by remember { mutableStateOf(0) }
        val projectTypes = listOf(
            NavItem("[Minecraft]") { gameType = 1},
            NavItem("[VRChat]") { gameType = 2},
            NavItem("[Pavlov VR]") { gameType = 3},
            NavItem("[Halo]") { gameType = 4}
        )
        NavBar(projectTypes, typingDelayInMs = 1) {}

        // Minecraft
        AnimatedVisibility(gameType == 1, enter = EnterTransition.None, exit = ExitTransition.None) {

            var projects: List<NavItem> by remember { mutableStateOf(listOf()) }
            LaunchedEffect(projects) {
                val response = client.get("https://api.modrinth.com/v2/search?facets=%5B%5B%22author%3AMyNamesRaph%22%5D%5D&limit=100")
                if (response.status == HttpStatusCode.OK) {
                    val searchResult : ModrinthSearch = response.body()
                    projects = searchResult.hits.map { NavItem("[${it.title} (${it.project_type.uppercase()}) ${it.downloads}↓]") { uriHandler.openUri("https://modrinth.com/mod/${it.slug}") } }
                }
                client.close()
            }

            VerticalList(projects)
        }

        // VRChat
        AnimatedVisibility(gameType == 2, enter = EnterTransition.None, exit = ExitTransition.None) {
            val worlds = listOf(
                NavItem("[ProjectGutenbergVRC VR E-Reader (Source)]") {uriHandler.openUri("https://github.com/MyNamesRaph/ProjectGutenbergVRC")},
                NavItem("[Secluded Paradise]") {uriHandler.openUri("https://vrchat.com/home/launch?worldId=wrld_776c40b8-99fa-4dfd-8a86-cc708db710ef")},
                NavItem("[Secluded Christmas Paradise]") {uriHandler.openUri("https://vrchat.com/home/launch?worldId=wrld_837f0234-8243-41a6-ab7f-fe9727c1f1d3")},
                NavItem("[Raph's Basement 2.0]") {uriHandler.openUri("https://vrchat.com/home/launch?worldId=wrld_8e7bde5f-9d29-4398-8eb5-e7adcf53ebbf")},
                NavItem("[Raph's Basement 1.0]") {uriHandler.openUri("https://vrchat.com/home/launch?worldId=wrld_4fb1c506-65eb-4524-ae29-aab437ea97fb")},
                NavItem("[Bad Apple!! But It's VRChat]") {uriHandler.openUri("https://vrchat.com/home/launch?worldId=wrld_8f63fa64-5fa1-4015-a5c8-60fcaea320e1")},
                NavItem("[Mimikyu Plush Gaussian Splat Test]") {uriHandler.openUri("https://vrchat.com/home/launch?worldId=wrld_4052c53f-0a40-46db-8227-bc88c392269c")},
            )

            VerticalList(worlds)
        }
        // Pavlov
        AnimatedVisibility(gameType == 3, enter = EnterTransition.None, exit = ExitTransition.None) {
            val mods = listOf(
                NavItem("[Pavlov VR Mods Source Repository]") {uriHandler.openUri("https://github.com/MyNamesRaph/Raph-s-Pavlov-VR-Mods")},
                NavItem("[Raph's FFA Snipers Only Gamemode]") {uriHandler.openUri("https://mod.io/g/pavlov/m/raphs-ffa-snipers-only-gamemode#description")},
                NavItem("[Raph's Stop Slowing Down Mod]") {uriHandler.openUri("https://mod.io/g/pavlov/m/raphs-stop-slowing-down-mod#description")},
                NavItem("[Raph's Personalized Skins Mod]") {uriHandler.openUri("https://mod.io/g/pavlov/m/raphs-personalized-skins-mod#description")}
            )

            VerticalList(mods)
        }
        //Halo
        AnimatedVisibility(gameType == 4, enter = EnterTransition.None, exit = ExitTransition.None) {
            Column(Modifier.fillMaxSize().safeContentPadding()) {
                AnimatedText(
                    text = """
All Halo:Reach maps and custom gametypes are available on Halo:MCC's file share under MyNamesRaph.
Halo 1 mods are currently in the works and will be listed here when ready.""",
                    color = MaterialTheme.colorScheme.primaryContainer,
                    modifier = Modifier.padding(start = 10.dp),
                    fontSize = 25.sp,
                    lineHeight = 25.sp,
                    onAnimationComplete = {},
                    typingDelayInMs = 1L
                )
            }
        }
    }
}

@Composable
fun Web() {
    val client = HttpClient {
        install(ContentNegotiation) {
            json(Json)
        }
    }
    val uriHandler = LocalUriHandler.current

    Column(Modifier.fillMaxSize().safeContentPadding()) {
        Text("", fontSize = 25.sp)

        val apps = listOf(
            NavItem("[Expo SAT | PHP]") {uriHandler.openUri("https://exposat.cegepvicto.ca/liste-developpeurs")},
            NavItem("[MC Player API | Deno Fresh | (Source Only)]") {uriHandler.openUri("https://github.com/MyNamesRaph/mc-player-api")},
            NavItem("[Livingdex Tracker | Flutter | (Source Only]") {uriHandler.openUri("https://github.com/MyNamesRaph/LivingDex-Tracker")},
            NavItem("[Todo List | Kotlin Multiplatform (JVM Server -> JS Client) | (Source Only)]") {uriHandler.openUri("https://github.com/MyNamesRaph/KotlinMultiplatform-todolist")},
            NavItem("[Whack a mole | Flutter | (Source Only)]") {uriHandler.openUri("https://github.com/MyNamesRaph/whack_a_mole_flutter")},
            NavItem("[Memory Game | Swift | (Source Only)]") {uriHandler.openUri("https://github.com/MyNamesRaph/MemoryGame")},
            NavItem("[Christmas Bot | Discord.js | (Source Only)") {uriHandler.openUri("https://github.com/MyNamesRaph/christmasBot")},
            NavItem("[Pokemon RGB | Phaser | (Live Demo)") {uriHandler.openUri("https://mynamesraph.github.io/Programmation%201/Phaser/pokemonRGB/")}
        )

        VerticalList(apps)
    }
}

@Composable
fun Other() {
    val client = HttpClient {
        install(ContentNegotiation) {
            json(Json)
        }
    }
    val uriHandler = LocalUriHandler.current

    Column(Modifier.fillMaxSize().safeContentPadding()) {
        Text("", fontSize = 25.sp)

        val apps = listOf(
            NavItem("[SimpleMCServerManager]") {uriHandler.openUri("https://github.com/MyNamesRaph/SimpleMCServerManager")},
            NavItem("[Unity Krita Exporter Windows]") {uriHandler.openUri("https://github.com/MyNamesRaph/unity_krita_exporter_windows")},
            NavItem("[C++ CHIP-8 Emulator (Abandoned/WIP)]") {uriHandler.openUri("https://github.com/MyNamesRaph/CHIP-8")},
        )

        VerticalList(apps)
    }
}