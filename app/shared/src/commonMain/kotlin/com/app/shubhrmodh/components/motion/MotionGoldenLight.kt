package com.app.shubhrmodh.components.motion

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

// Metallic Gold Color Palette
val GoldBaseDark = Color(0xFF0F0E0D)
val GoldSurfaceDark = Color(0xFF191714)
val GoldAccentDeep = Color(0xFF7A5C28)
val GoldAccentMid = Color(0xFFD4AF37)
val GoldAccentBright = Color(0xFFFFF7DB)
val GoldBorderAccent = Color(0xFFE5C158)

/**
 * Modifier that applies a motion-responsive interactive golden light sheen.
 * Reacts to physical device rotation/tilt on Android (via TYPE_ROTATION_VECTOR)
 * and touch/drag gestures on non-sensor or web targets.
 */
fun Modifier.motionGoldenLightSheen(
    shape: Shape = RoundedCornerShape(20.dp),
    baseColor: Color = GoldSurfaceDark,
    enableTouchFallback: Boolean = true,
): Modifier = composed {
    val tiltState by rememberDeviceOrientationAsState()
    var dragPitch by remember { mutableStateOf(0f) }
    var dragRoll by remember { mutableStateOf(0f) }

    val effectivePitch = if (tiltState.isAvailable) tiltState.pitch else dragPitch
    val effectiveRoll = if (tiltState.isAvailable) tiltState.roll else dragRoll

    // Physics-based spring animation for buttery-smooth light response
    val animPitch by animateFloatAsState(
        targetValue = effectivePitch,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioNoBouncy,
            stiffness = Spring.StiffnessLow,
        ),
        label = "goldenLightPitch",
    )
    val animRoll by animateFloatAsState(
        targetValue = effectiveRoll,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioNoBouncy,
            stiffness = Spring.StiffnessLow,
        ),
        label = "goldenLightRoll",
    )

    val modifierWithTouch = if (enableTouchFallback && !tiltState.isAvailable) {
        this.pointerInput(Unit) {
            detectDragGestures(
                onDrag = { change, dragAmount ->
                    change.consume()
                    dragRoll = (dragRoll + dragAmount.x / (size.width * 0.5f)).coerceIn(-1f, 1f)
                    dragPitch = (dragPitch + dragAmount.y / (size.height * 0.5f)).coerceIn(-1f, 1f)
                },
                onDragEnd = {
                    dragRoll = 0f
                    dragPitch = 0f
                },
                onDragCancel = {
                    dragRoll = 0f
                    dragPitch = 0f
                }
            )
        }
    } else {
        this
    }

    modifierWithTouch
        .clip(shape)
        .drawWithCache {
            val angleRad = atan2(animPitch.toDouble(), animRoll.toDouble()).toFloat()
            val tiltMagnitude = sqrt((animPitch * animPitch + animRoll * animRoll).toDouble())
                .toFloat()
                .coerceIn(0f, 1f)

            val centerOffset = Offset(
                x = size.width * (0.5f + animRoll * 0.45f),
                y = size.height * (0.5f + animPitch * 0.45f),
            )

            val lineLength = size.maxDimension * 1.35f
            val dx = lineLength * cos(angleRad)
            val dy = lineLength * sin(angleRad)

            val start = Offset(centerOffset.x - dx, centerOffset.y - dy)
            val end = Offset(centerOffset.x + dx, centerOffset.y + dy)

            val goldenLightBrush = Brush.linearGradient(
                colors = listOf(
                    GoldBaseDark,
                    GoldAccentDeep.copy(alpha = 0.15f),
                    GoldAccentMid.copy(alpha = 0.45f + 0.35f * tiltMagnitude),
                    GoldAccentBright.copy(alpha = 0.95f), // High-intensity metallic sheen beam
                    GoldAccentMid.copy(alpha = 0.45f + 0.35f * tiltMagnitude),
                    GoldAccentDeep.copy(alpha = 0.15f),
                    GoldBaseDark,
                ),
                start = start,
                end = end,
            )

            onDrawWithContent {
                drawRect(color = baseColor)
                drawRect(brush = goldenLightBrush)
                drawContent()
            }
        }
}

/**
 * High-level Card component wrapped in the Motion-Responsive Golden Light layer.
 */
@Composable
fun MotionGoldenLightCard(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(20.dp),
    borderWidth: Dp = 1.dp,
    borderColor: Color = GoldBorderAccent.copy(alpha = 0.6f),
    content: @Composable BoxScope.() -> Unit,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .border(borderWidth, borderColor, shape)
            .motionGoldenLightSheen(shape = shape),
        content = content,
    )
}
