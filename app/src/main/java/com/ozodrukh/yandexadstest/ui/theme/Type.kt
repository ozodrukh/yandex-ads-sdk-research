package com.ozodrukh.yandexadstest.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp

val DemoAppTypography = Typography(
    displayLarge = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 40.sp,
        lineHeight = 48.sp,
        letterSpacing = (-0.4).sp
    ),
    displayMedium = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 34.sp,
        lineHeight = 40.sp,
        letterSpacing = (-0.3).sp
    ),
    displaySmall = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 28.sp,
        lineHeight = 34.sp,
        letterSpacing = (-0.2).sp
    ),
    headlineLarge = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 24.sp,
        lineHeight = 30.sp
    ),
    headlineMedium = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 26.sp
    ),
    titleLarge = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 20.sp,
        lineHeight = 26.sp,
        letterSpacing = 0.02.em
    ),
    titleMedium = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 17.sp,
        lineHeight = 22.sp,
        letterSpacing = 0.02.em
    ),
    titleSmall = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 15.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.02.em
    ),
    bodyLarge = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.02.em
    ),
    bodyMedium = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.02.em
    ),
    bodySmall = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 18.sp,
        letterSpacing = 0.02.em
    ),
    labelLarge = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 13.sp,
        lineHeight = 18.sp,
        letterSpacing = 0.02.em
    ),
    labelMedium = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.02.em
    ),
    labelSmall = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 13.sp,
        letterSpacing = 0.02.em
    )
)

@Immutable
data class DemoAppTextRoles(
    val articleTitle: TextStyle,
    val articleHeadline: TextStyle,
    val cardTitle: TextStyle,
    val settingsTitle: TextStyle,
    val settingsLabel: TextStyle,
    val cardCompactTitle: TextStyle,
    val navigationTitle: TextStyle,
    val screenTitle: TextStyle,
    val sectionLabel: TextStyle,
    val articleBody: TextStyle,
    val meta: TextStyle,
    val buttonLabel: TextStyle,
    val actionButtonLabel: TextStyle,
    val chipLabel: TextStyle,
    val chipMetric: TextStyle,
    val inputTitle: TextStyle,
    val inputLabel: TextStyle,
    val inputText: TextStyle,
    val inputPlaceholder: TextStyle,
    val inputHelper: TextStyle,
    val snackbarMessage: TextStyle,
    val snackbarAction: TextStyle,
    val caption: TextStyle,
    val commentReply: TextStyle,
)

val AppTextRoles = DemoAppTextRoles(
    articleTitle = DemoAppTypography.displaySmall,
    articleHeadline = DemoAppTypography.titleLarge,
    settingsTitle = DemoAppTypography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
    settingsLabel = DemoAppTypography.bodyMedium.copy(fontWeight = FontWeight.Normal),
    cardTitle = DemoAppTypography.titleSmall,
    cardCompactTitle = DemoAppTypography.titleMedium,
    navigationTitle = DemoAppTypography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
    screenTitle = DemoAppTypography.titleMedium,
    sectionLabel = DemoAppTypography.labelLarge,
    articleBody = DemoAppTypography.bodyLarge,
    meta = DemoAppTypography.bodyMedium,
    buttonLabel = DemoAppTypography.titleSmall.copy(
        fontSize = 15.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.3.sp
    ),
    actionButtonLabel = DemoAppTypography.bodySmall.copy(
        fontSize = 13.sp,
        lineHeight = 18.sp,
        letterSpacing = 0.26.sp,
        fontWeight = FontWeight.Normal
    ),
    chipLabel = DemoAppTypography.labelMedium,
    chipMetric = DemoAppTypography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
    inputTitle = DemoAppTypography.labelSmall.copy(fontWeight = FontWeight.Normal),
    inputLabel = DemoAppTypography.bodyMedium.copy(fontSize = 16.sp, lineHeight = 20.sp),
    inputText = DemoAppTypography.bodyMedium,
    inputPlaceholder = DemoAppTypography.bodyMedium,
    inputHelper = DemoAppTypography.bodySmall.copy(fontSize = 13.sp, lineHeight = 18.sp),
    snackbarMessage = DemoAppTypography.bodyMedium,
    snackbarAction = DemoAppTypography.labelLarge,
    caption = DemoAppTypography.labelSmall,
    commentReply = DemoAppTypography.bodyLarge.copy(fontWeight = FontWeight.SemiBold)
)

val LocalDemoAppTextRoles = staticCompositionLocalOf { AppTextRoles }
