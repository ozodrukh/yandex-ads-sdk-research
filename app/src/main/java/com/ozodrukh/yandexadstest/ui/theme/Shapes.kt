package com.ozodrukh.yandexadstest.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Immutable
data class DemoAppShapes(
    val xSmall: Dp = 6.dp,
    val small: Dp = 10.dp,
    val compact: Dp = 12.dp,
    val medium: Dp = 16.dp,
    val large: Dp = 24.dp,
    val xLarge: Dp = 32.dp,
    val pill: Dp = 999.dp
)

val LocalDemoAppShapes = staticCompositionLocalOf { DemoAppShapes() }
