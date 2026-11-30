package com.app.shubhrmodh.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

val LocalDarkTheme = staticCompositionLocalOf { true }

val AndroidDarkBg = Color(0xFF070A0F)
val AndroidCardDark = Color(0xFF0F172A)
val AndroidCardInner = Color(0xFF162032)
val AndroidTextWhite = Color(0xFFF8FAFC)
val AndroidGreenAccent = Color(0xFF00E676)
val AndroidGreenDarkContainer = Color(0xFF0D3322)
val AndroidSoftGrey = Color(0xFF94A3B8)
val AndroidBorderDark = Color(0xFF1E293B)

val WarmOffWhite = AndroidDarkBg
val PureCardWhite = AndroidCardDark
val DeepCharcoal = AndroidTextWhite
val CobaltBlue = Color(0xFF3B82F6)
val SoftGrey = AndroidSoftGrey
val SubtleBorderColor = AndroidBorderDark
val AccentBlueLight = AndroidGreenDarkContainer

val RealPureBlack = Color(0xFF000000)
val RealPureWhite = Color(0xFFFFFFFF)

val PureBlack: Color
    @Composable get() = AndroidDarkBg

val PureWhite: Color
    @Composable get() = AndroidTextWhite

val White90: Color
    @Composable get() = Color(0xFDF8FAFC)

val White70: Color
    @Composable get() = AndroidSoftGrey

val White50: Color
    @Composable get() = Color(0x9994A3B8)

val White30: Color
    @Composable get() = Color(0x4D94A3B8)

val White15: Color
    @Composable get() = Color(0xFF1E293B)

val White08: Color
    @Composable get() = Color(0xFF0F172A)

val White05: Color
    @Composable get() = Color(0xFF0D3322)

val Black90: Color
    @Composable get() = AndroidDarkBg

val Black80: Color
    @Composable get() = AndroidCardInner

val BorderWhite: Color
    get() = AndroidBorderDark

val BorderWhiteBold: Color = Color(0xFF334155)

private val AndroidGreenDarkColors = darkColorScheme(
    primary = AndroidGreenAccent,
    onPrimary = Color(0xFF070A0F),
    primaryContainer = AndroidGreenDarkContainer,
    onPrimaryContainer = AndroidGreenAccent,
    secondary = Color(0xFF3B82F6),
    onSecondary = Color(0xFF070A0F),
    secondaryContainer = Color(0xFF1E293B),
    onSecondaryContainer = AndroidTextWhite,
    tertiary = Color(0xFF8B5CF6),
    onTertiary = Color(0xFF070A0F),
    background = AndroidDarkBg,
    onBackground = AndroidTextWhite,
    surface = AndroidCardDark,
    onSurface = AndroidTextWhite,
    surfaceVariant = AndroidCardInner,
    onSurfaceVariant = AndroidSoftGrey,
    outline = AndroidBorderDark,
    outlineVariant = BorderWhiteBold,
)

@Composable
fun PortfolioTheme(
    darkTheme: Boolean = true, content: @Composable () -> Unit
) {
    CompositionLocalProvider(
        LocalDarkTheme provides true
    ) {
        MaterialTheme(
            colorScheme = AndroidGreenDarkColors, content = content
        )
    }
}
