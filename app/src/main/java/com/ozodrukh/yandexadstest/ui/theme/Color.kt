package com.ozodrukh.yandexadstest.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

private val Blue500 = Color(0xFF3498db)
private val Blue600 = Color(0xFF007DB6)
private val Blue200 = Color(0xFF75D1FF)
private val Gray1001 = Color(0xFF303030)
private val Gray1000 = Color(0xFF1b1b1b)
private val Gray950 = Color(0xFF212121)
private val Gray900 = Color(0xFF262626)
private val Gray800 = Color(0xFF4b4b4b)
private val Gray750 = Color(0xFF626262)
private val Gray600 = Color(0xFF999999)
private val Gray500 = Color(0xFFafafaf)
private val Gray400 = Color(0xFFe4e4e4)
private val Gray300 = Color(0xFFf1f1f1)
private val Gray200 = Color(0xFFf6f6f6)
private val White = Color(0xFFFFFFFF)
private val Green500 = Color(0xFF22b529)
private val Red500 = Color(0xFFE83b3b)
private val Orange500 = Color(0xFFFfbf50)

val LightColorSchemeSeed = androidx.compose.material3.lightColorScheme(
    primary = Blue500,
    onPrimary = White,
    primaryContainer = Blue200,
    onPrimaryContainer = Gray1001,
    background = White,
    onBackground = Gray1001,
    surface = White,
    onSurface = Gray1000,
    surfaceVariant = Gray200,
    onSurfaceVariant = Gray750,
    outline = Gray400,
    error = Red500,
    onError = White
)

val DarkColorSchemeSeed = androidx.compose.material3.darkColorScheme(
    primary = Blue200,
    onPrimary = Gray1001,
    primaryContainer = Blue600,
    onPrimaryContainer = White,
    background = Gray1001,
    onBackground = White,
    surface = Gray1000,
    onSurface = White,
    surfaceVariant = Gray950,
    onSurfaceVariant = Gray400,
    outline = Gray750,
    error = Red500,
    onError = White
)

@Immutable
data class DemoAppColors(
    val accent: Color,
    val accentMuted: Color,
    val accentStrong: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val textTertiary: Color,
    val textInverse: Color,
    val textPositive: Color,
    val textNegative: Color,
    val surfaceMuted: Color,
    val surfaceRaised: Color,
    val surfaceAccent: Color,
    val surfaceCanvas: Color,
    val surfaceInverse: Color,
    val surfaceOverlay: Color,
    val divider: Color,
    val dividerStrong: Color,
    val selectedSurface: Color,
    val selectedContent: Color,
    val surfaceSubtle: Color,
    val disabledSurface: Color,
    val disabledContent: Color,
    val inputBackground: Color,
    val inputBorder: Color,
    val inputActiveBorder: Color,
    val inputErrorBorder: Color,
    val inputDisabledBorder: Color,
    val inputPlaceholder: Color,
    val inputTextDisabled: Color,
    val inputHelperText: Color,
    val inputHelperError: Color,
    val inputTitle: Color,
    val inputTitleDisabled: Color,
    val inputTitleError: Color,
    val inputClearButtonBackground: Color,
    val inputClearButtonIcon: Color,
    val inputBadgeBackground: Color,
    val inputBadgeIcon: Color,
    val progressTrack: Color,
    val progressFill: Color,
    val snackbarContainer: Color,
    val snackbarContent: Color,
    val snackbarAction: Color,
    val spinnerIntermidiate: Color,
    val success: Color,
    val warning: Color,
    val negative: Color
)

val LightAppTheme = DemoAppColors(
    accent = Blue500,
    accentMuted = Blue200,
    accentStrong = Blue600,
    textPrimary = Gray1001,
    textSecondary = Gray600,
    textTertiary = Gray600,
    textInverse = White,
    textPositive = Green500,
    textNegative = Red500,
    surfaceMuted = Gray200,
    surfaceRaised = White,
    surfaceAccent = Blue200.copy(alpha = 0.24f),
    surfaceCanvas = Color(0xFFF7F8FB),
    surfaceInverse = Gray1001,
    surfaceOverlay = Color(0xFFf1f1f1),
    divider = Gray300,
    dividerStrong = Gray400,
    selectedSurface = Gray1001,
    selectedContent = White,
    surfaceSubtle = Gray300,
    disabledSurface = Gray200,
    disabledContent = Gray500,
    inputBackground = White,
    inputBorder = Gray300,
    inputPlaceholder = Gray500,
    inputActiveBorder = Blue500,
    inputErrorBorder = Red500,
    inputDisabledBorder = Gray300,
    inputTextDisabled = Gray500,
    inputHelperText = Gray600,
    inputHelperError = Red500,
    inputTitle = Gray600,
    inputTitleDisabled = Gray500,
    inputTitleError = Red500,
    inputClearButtonBackground = Gray300,
    inputClearButtonIcon = Gray600,
    inputBadgeBackground = Green500,
    inputBadgeIcon = White,
    progressTrack = Color.Transparent,
    progressFill = Gray1001,
    snackbarContainer = White,
    snackbarContent = Gray1000,
    snackbarAction = Blue500,
    success = Green500,
    warning = Orange500,
    negative = Red500,
    spinnerIntermidiate = Gray600,
)

val DarkAppTheme = DemoAppColors(
    accent = Blue500,
    accentMuted = Blue600,
    accentStrong = Blue200,
    textPrimary = White,
    textSecondary = Gray400,
    textTertiary = Gray500,
    textInverse = Gray200,
    textPositive = Green500,
    textNegative = Red500,
    surfaceMuted = Gray950,
    surfaceRaised = Gray950,
    surfaceAccent = Blue600.copy(alpha = 0.4f),
    surfaceCanvas = Gray1000,
    surfaceInverse = White,
    surfaceOverlay = Gray800,
    divider = Gray800,
    dividerStrong = Gray750,
    selectedSurface = White,
    selectedContent = Gray1001,
    surfaceSubtle = Gray800,
    disabledSurface = Gray900,
    disabledContent = Gray600,
    inputBackground = Gray950,
    inputBorder = Gray800,
    inputPlaceholder = Gray600,
    inputActiveBorder = Blue500,
    inputErrorBorder = Red500,
    inputDisabledBorder = Gray800,
    inputTextDisabled = Gray600,
    inputHelperText = Gray500,
    inputHelperError = Red500,
    inputTitle = Gray600,
    inputTitleDisabled = Gray750,
    inputTitleError = Red500,
    inputClearButtonBackground = Gray800,
    inputClearButtonIcon = Gray500,
    inputBadgeBackground = Green500,
    inputBadgeIcon = White,
    progressTrack = Color.Transparent,
    progressFill = Gray200,
    snackbarContainer = Gray1001,
    snackbarContent = White,
    snackbarAction = Blue200,
    success = Green500,
    warning = Orange500,
    negative = Red500,
    spinnerIntermidiate = Gray500,
)
