package com.ozodrukh.yandexadstest.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Immutable
data class DemoAppSpacing(
    val xxSmall: Dp = 2.dp,
    val xSmall: Dp = 4.dp,
    val small: Dp = 8.dp,
    val medium: Dp = 12.dp,
    val mediumLarge: Dp = 14.dp,
    val regular: Dp = 16.dp,
    val large: Dp = 20.dp,
    val xLargeCompact: Dp = 24.dp,
    val xLarge: Dp = 32.dp,
    val xxLarge: Dp = 40.dp,

    val screenMargin: Dp = 16.dp,
    val blockGap: Dp = 16.dp,
    val sectionGap: Dp = 24.dp,
    val navigationInset: Dp = 24.dp,
    val buttonHeight: Dp = 48.dp,
    val iconButtonLargeSize: Dp = 44.dp,
    val iconButtonSmallSize: Dp = 32.dp,
    val iconButtonInlineSize: Dp = 24.dp,
    val closeButtonSize: Dp = 32.dp,
    val actionButtonSize: Dp = 88.dp,
    val actionButtonIconSize: Dp = 48.dp,
    val inputHeight: Dp = 52.dp,
    val compactInputHeight: Dp = 32.dp,
    val navigationBarHeight: Dp = 64.dp,
    val topBarHeight: Dp = 48.dp,
    val cardPadding: Dp = 16.dp
)

val LocalDemoAppSpacing = staticCompositionLocalOf { DemoAppSpacing() }

object Spacing {
    val current: DemoAppSpacing
        @androidx.compose.runtime.Composable
        get() = LocalDemoAppSpacing.current
}
