package com.app.shubhrmodh.navigation

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import com.app.shubhrmodh.data.ProjectItem

sealed interface NavKey {
    val title: String

    data object WebPortfolio : NavKey {
        override val title = "Editorial Portfolio"
    }

    data object Home : NavKey {
        override val title = "Launcher"
    }

    data object About : NavKey {
        override val title = "Device Info (About Me)"
    }

    data object Experience : NavKey {
        override val title = "Work History"
    }

    data object Projects : NavKey {
        override val title = "Projects"
    }

    data class ProjectDetail(val project: ProjectItem) : NavKey {
        override val title = project.name
    }

    data object Skills : NavKey {
        override val title = "Tech Stack"
    }

    data object Achievements : NavKey {
        override val title = "Honors"
    }

    data object Contact : NavKey {
        override val title = "Phone & Dial"
    }

    data object Recents : NavKey {
        override val title = "Overview"
    }

    data object ProblemSolver : NavKey {
        override val title = "AI Problem Solver"
    }

    data object Chat : NavKey {
        override val title = "Instant Messaging"
    }
}

class Nav3BackStack(
    initial: NavKey = NavKey.WebPortfolio
) {
    val stack = mutableStateListOf<NavKey>(initial)

    val current: NavKey
        get() = stack.lastOrNull() ?: NavKey.WebPortfolio

    val canGoBack: Boolean
        get() = stack.size > 1

    fun navigateTo(key: NavKey, singleTop: Boolean = true) {
        if (singleTop && stack.lastOrNull() == key) {
            return
        }
        stack.add(key)
    }

    fun pop(): Boolean {
        if (canGoBack) {
            stack.removeLastOrNull()
            return true
        }
        return false
    }

    fun popToPortfolio() {
        stack.clear()
        stack.add(NavKey.WebPortfolio)
    }

    fun popToHome() {
        stack.clear()
        stack.add(NavKey.Home)
    }

    companion object {
        val Saver: Saver<Nav3BackStack, List<String>> =
            Saver(save = { backStack -> backStack.stack.map { it.title } }, restore = { savedList ->
                val backStack = Nav3BackStack()
                backStack.stack.clear()
                if (savedList.isNotEmpty()) {
                    savedList.forEach { title ->
                        val key = when (title) {
                            NavKey.WebPortfolio.title -> NavKey.WebPortfolio
                            NavKey.Home.title -> NavKey.Home
                            NavKey.About.title -> NavKey.About
                            NavKey.Experience.title -> NavKey.Experience
                            NavKey.Projects.title -> NavKey.Projects
                            NavKey.Skills.title -> NavKey.Skills
                            NavKey.Achievements.title -> NavKey.Achievements
                            NavKey.Contact.title -> NavKey.Contact
                            NavKey.Recents.title -> NavKey.Recents
                            NavKey.ProblemSolver.title -> NavKey.ProblemSolver
                            NavKey.Chat.title -> NavKey.Chat
                            else -> NavKey.WebPortfolio
                        }
                        backStack.stack.add(key)
                    }
                } else {
                    backStack.stack.add(NavKey.WebPortfolio)
                }
                backStack
            })
    }
}

@Composable
fun rememberNav3BackStack(initial: NavKey = NavKey.WebPortfolio): Nav3BackStack {
    return rememberSaveable(saver = Nav3BackStack.Saver) {
        Nav3BackStack(initial)
    }
}

@Composable
fun NavDisplay(
    backStack: Nav3BackStack, modifier: Modifier = Modifier, content: @Composable (NavKey) -> Unit
) {
    AnimatedContent(
        targetState = backStack.current, transitionSpec = {
            val easing = FastOutSlowInEasing
            if (targetState == NavKey.WebPortfolio) {
                (fadeIn(animationSpec = tween(250, easing = easing)) + scaleIn(
                    initialScale = 0.96f, animationSpec = tween(250, easing = easing)
                )).togetherWith(
                    fadeOut(animationSpec = tween(200, easing = easing)) + scaleOut(
                        targetScale = 1.04f, animationSpec = tween(200, easing = easing)
                    )
                )
            } else if (targetState == NavKey.Home) {
                (fadeIn(animationSpec = tween(250, easing = easing)) + scaleIn(
                    initialScale = 0.94f, animationSpec = tween(250, easing = easing)
                )).togetherWith(
                    fadeOut(animationSpec = tween(200, easing = easing)) + scaleOut(
                        targetScale = 1.04f, animationSpec = tween(200, easing = easing)
                    )
                )
            } else if (initialState == NavKey.Home || initialState == NavKey.WebPortfolio) {
                (fadeIn(animationSpec = tween(280, easing = easing)) + scaleIn(
                    initialScale = 1.04f, animationSpec = tween(280, easing = easing)
                )).togetherWith(
                    fadeOut(animationSpec = tween(220, easing = easing)) + scaleOut(
                        targetScale = 0.96f, animationSpec = tween(220, easing = easing)
                    )
                )
            } else {
                (slideInHorizontally(
                    initialOffsetX = { it / 2 }, animationSpec = tween(260, easing = easing)
                ) + fadeIn(animationSpec = tween(260, easing = easing))).togetherWith(
                    slideOutHorizontally(
                        targetOffsetX = { -it / 4 }, animationSpec = tween(260, easing = easing)
                    ) + fadeOut(animationSpec = tween(200, easing = easing))
                )
            }
        }, modifier = modifier.fillMaxSize(), label = "Nav3SceneTransition"
    ) { key ->
        Box(modifier = Modifier.fillMaxSize()) {
            content(key)
        }
    }
}
