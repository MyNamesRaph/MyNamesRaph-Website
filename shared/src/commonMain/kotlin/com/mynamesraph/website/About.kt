package com.mynamesraph.website

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mynamesraph.website.widgets.AnimatedText
import com.mynamesraph.website.widgets.NavBar
import com.mynamesraph.website.widgets.NavItem

@Composable
@Preview
fun About() {
    var lang by remember { mutableStateOf(0) }
    val items = listOf(
        NavItem("[English]") {lang = 1},
        NavItem("[Français]") {lang = 2}
    )
    NavBar(items) { lang = 1}


    AnimatedVisibility(lang == 1, enter = EnterTransition.None, exit = ExitTransition.None) {
        AnimatedText(
            text = """
                
*********
* About *
*********

Hello! I'm Raphaël Nadeau, a full-stack software developer based in Canada.

This is my personal website and portfolio where you'll be able to easily find everything I work on.
Tt is still a work in progress so make sure to check my [Github] if you cannot find a specific
project.

If you wish to contact me, head over to the [Contact] page.
If you're looking for my portfolio, head over to the [Projects] page.

This website was made using Kotlin Multiplatform, the full source code is available on my [GitHub].

More about me :

***********
* Hobbies *
***********
⁃ Video Games
⁃ Tabletop Games
⁃ Collecting weird and obsolete hardware

*******************
* Favourite Foods *
*******************
⁃ Cheesecake
⁃ Tacos
⁃ Sushi
⁃ Ramen""",
            color = MaterialTheme.colorScheme.primaryContainer,
            modifier = Modifier.padding(start = 10.dp),
            fontSize = 25.sp,
            lineHeight = 25.sp,
            onAnimationComplete = {},
            typingDelayInMs = 1L
        )
    }
    AnimatedVisibility(lang == 2, enter = EnterTransition.None, exit = ExitTransition.None) {
        AnimatedText(
            text = """
                                
Bonjour! Je m'appelle Raphaël Nadeau, un développeur full-stack situé au Canada.

Vous vous trouvez sur mon site web/portfolio où vous pourrez facilement trouver tous les projets sur
lesquelles j'ai travaillé. Le site est encore en construction, donc n'hésitez pas à visiter mon 
[GitHub] si vous ne pouvez pas trouver un projet spécifique.

Si vous voulez me contacter, allez à la page [Contact].
Si vous voulez consulter mon portfolio, allez à la page [Projects].

Ce site web a été fait à l'aide de Kotlin Multiplatform, le code source complet est disponible sur
mon [GitHub].

Plus à propos de moi :

***********
* Loisirs *
***********
⁃ Jeux-vidéo
⁃ Jeux de table
⁃ Collectionner des pièces d'ordinateur étranges et obsolètes.

****************
* Mets Favoris *
****************
⁃ Gâteau au fromage
⁃ Tacos
⁃ Sushi
⁃ Ramen""",
            color = MaterialTheme.colorScheme.primaryContainer,
            modifier = Modifier.padding(start = 10.dp),
            fontSize = 25.sp,
            lineHeight = 25.sp,
            onAnimationComplete = {},
            typingDelayInMs = 1L
        )
    }
}