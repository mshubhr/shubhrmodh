package com.app.shubhrmodh.components.motion

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp

fun Modifier.hoverScale(
    isHovered: Boolean,
    scale: Float = 1.025f,
    reduceMotion: Boolean = false,
): Modifier = composed {
    val animatedScale by animateFloatAsState(
        targetValue = if (isHovered && !reduceMotion) scale else 1.0f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow,
        ),
        label = "HoverScaleAnimation",
    )
    this.graphicsLayer {
        scaleX = animatedScale
        scaleY = animatedScale
    }
}

fun Modifier.pressScale(
    interactionSource: InteractionSource,
    scale: Float = 0.96f,
): Modifier = composed {
    var isPressed by remember { mutableStateOf(value = false) }

    LaunchedEffect(interactionSource) {
        interactionSource.interactions.collect { interaction ->
            when (interaction) {
                is PressInteraction.Press -> isPressed = true
                is PressInteraction.Release, is PressInteraction.Cancel -> isPressed = false
            }
        }
    }

    val animatedScale by animateFloatAsState(
        targetValue = if (isPressed) scale else 1.0f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioNoBouncy,
            stiffness = Spring.StiffnessHigh,
        ),
        label = "PressScaleAnimation",
    )
    this.graphicsLayer {
        scaleX = animatedScale
        scaleY = animatedScale
    }
}

fun createAnimatedGreenMatrix(progress: Float): ColorFilter? {
    if (progress <= 0.001f) return null

    val p = progress.coerceIn(0f, 1f)

    val targetR = 0.2392f / 3f
    val targetG = 0.8627f / 3f
    val targetB = 0.5176f / 3f

    val rR = ((1f - p) * (1f / 3f)) + (p * targetR)
    val rG = ((1f - p) * (1f / 3f)) + (p * targetG)
    val rB = ((1f - p) * (1f / 3f)) + (p * targetB)

    return ColorFilter.colorMatrix(
        ColorMatrix(
            floatArrayOf(
                rR, rR, rR, 0f, 0f,
                rG, rG, rG, 0f, 0f,
                rB, rB, rB, 0f, 0f,
                0f, 0f, 0f, 1f, 0f,
            ),
        ),
    )
}

@Composable
fun rememberFloatingOffset(
    reduceMotion: Boolean = false,
    maxOffsetDp: Float = 6f,
): androidx.compose.ui.unit.Dp {
    if (reduceMotion) return 0.dp

    val infiniteTransition =
        androidx.compose.animation.core.rememberInfiniteTransition(label = "FloatingTransition")
    val rawPhase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 2f * kotlin.math.PI.toFloat(),
        animationSpec = androidx.compose.animation.core.infiniteRepeatable(
            animation = tween(
                durationMillis = 4500,
                easing = androidx.compose.animation.core.LinearEasing,
            ),
            repeatMode = androidx.compose.animation.core.RepeatMode.Restart,
        ),
        label = "FloatingPhase",
    )

    val offsetY = (kotlin.math.sin(rawPhase.toDouble()).toFloat() * maxOffsetDp)
    return offsetY.dp
}

data class ParallaxOffset(
    val targetX: Float = 0f,
    val targetY: Float = 0f,
)

@Composable
fun rememberAnimatedParallax(
    targetOffset: ParallaxOffset,
    reduceMotion: Boolean = false,
    maxShiftX: Float = 16f,
    maxShiftY: Float = 10f,
): androidx.compose.ui.geometry.Offset {
    if (reduceMotion) return androidx.compose.ui.geometry.Offset.Zero

    val animX by animateFloatAsState(
        targetValue = targetOffset.targetX * maxShiftX,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioLowBouncy,
            stiffness = Spring.StiffnessLow,
        ),
        label = "ParallaxX",
    )
    val animY by animateFloatAsState(
        targetValue = targetOffset.targetY * maxShiftY,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioLowBouncy,
            stiffness = Spring.StiffnessLow,
        ),
        label = "ParallaxY",
    )

    return androidx.compose.ui.geometry.Offset(animX, animY)
}

data class KatanaSlash(
    val startX: Float,
    val startY: Float,
    val endX: Float,
    val endY: Float,
    val progress: Float,
    val color: androidx.compose.ui.graphics.Color = androidx.compose.ui.graphics.Color(0xFF00E676),
)

@Suppress("unused")
fun androidx.compose.ui.graphics.drawscope.DrawScope.drawKatanaSlash(
    slash: KatanaSlash,
) {
    if ((slash.progress <= 0f) || (slash.progress >= 1f)) return
    val alpha = (1f - slash.progress).coerceIn(0f, 1f)
    val headProgress = (slash.progress * 1.3f).coerceAtMost(1f)
    val tailProgress = (slash.progress * 0.8f).coerceAtLeast(0f)

    val currentStartX = slash.startX + ((slash.endX - slash.startX) * tailProgress)
    val currentStartY = slash.startY + ((slash.endY - slash.startY) * tailProgress)
    val currentEndX = slash.startX + ((slash.endX - slash.startX) * headProgress)
    val currentEndY = slash.startY + ((slash.endY - slash.startY) * headProgress)

    drawLine(
        color = slash.color.copy(alpha = alpha * 0.4f),
        start = androidx.compose.ui.geometry.Offset(currentStartX, currentStartY),
        end = androidx.compose.ui.geometry.Offset(currentEndX, currentEndY),
        strokeWidth = 10f,
        cap = androidx.compose.ui.graphics.StrokeCap.Round,
    )

    drawLine(
        color = androidx.compose.ui.graphics.Color.White.copy(alpha = alpha * 0.95f),
        start = androidx.compose.ui.geometry.Offset(currentStartX, currentStartY),
        end = androidx.compose.ui.geometry.Offset(currentEndX, currentEndY),
        strokeWidth = 3f,
        cap = androidx.compose.ui.graphics.StrokeCap.Round,
    )
}
