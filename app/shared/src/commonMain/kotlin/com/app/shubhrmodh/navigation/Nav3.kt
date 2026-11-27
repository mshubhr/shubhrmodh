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
import androidx.compose.runtime.remember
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
}

/**
 * Custom Navigation 3-inspired type-safe backstack manager supporting singleTop, pop operations,
 * and deterministic root resets.
 */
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

    fun replaceTop(key: NavKey) {
        if (stack.isNotEmpty()) {
            stack.removeAt(stack.size - 1)
        }
        stack.add(key)
    }

    fun popToPortfolio() {
        stack.clear()
        stack.add(NavKey.WebPortfolio)
    }

    fun popToHome() {
        stack.clear()
        stack.add(NavKey.Home)
    }

    fun removeEntry(key: NavKey) {
        if (stack.size > 1) {
            stack.remove(key)
        }
    }
}

@Composable
fun rememberNav3BackStack(initial: NavKey = NavKey.WebPortfolio): Nav3BackStack {
    return remember { Nav3BackStack(initial) }
}

@Composable
fun NavDisplay(
    backStack: Nav3BackStack,
    modifier: Modifier = Modifier,
    content: @Composable (NavKey) -> Unit
) {
    AnimatedContent(
        targetState = backStack.current,
        transitionSpec = {
            val easing = FastOutSlowInEasing
            if (targetState == NavKey.WebPortfolio) {
                (fadeIn(animationSpec = tween(250, easing = easing)) + scaleIn(initialScale = 0.96f, animationSpec = tween(250, easing = easing)))
                    .togetherWith(fadeOut(animationSpec = tween(200, easing = easing)) + scaleOut(targetScale = 1.04f, animationSpec = tween(200, easing = easing)))
            } else if (targetState == NavKey.Home) {
                (fadeIn(animationSpec = tween(250, easing = easing)) + scaleIn(initialScale = 0.94f, animationSpec = tween(250, easing = easing)))
                    .togetherWith(fadeOut(animationSpec = tween(200, easing = easing)) + scaleOut(targetScale = 1.04f, animationSpec = tween(200, easing = easing)))
            } else if (initialState == NavKey.Home || initialState == NavKey.WebPortfolio) {
                (fadeIn(animationSpec = tween(280, easing = easing)) + scaleIn(initialScale = 1.04f, animationSpec = tween(280, easing = easing)))
                    .togetherWith(fadeOut(animationSpec = tween(220, easing = easing)) + scaleOut(targetScale = 0.96f, animationSpec = tween(220, easing = easing)))
            } else {
                (slideInHorizontally(initialOffsetX = { it / 2 }, animationSpec = tween(260, easing = easing)) + fadeIn(animationSpec = tween(260, easing = easing)))
                    .togetherWith(slideOutHorizontally(targetOffsetX = { -it / 4 }, animationSpec = tween(260, easing = easing)) + fadeOut(animationSpec = tween(200, easing = easing)))
            }
        },
        modifier = modifier.fillMaxSize(),
        label = "Nav3SceneTransition"
    ) { key ->
        Box(modifier = Modifier.fillMaxSize()) {
            content(key)
        }
    }
}
