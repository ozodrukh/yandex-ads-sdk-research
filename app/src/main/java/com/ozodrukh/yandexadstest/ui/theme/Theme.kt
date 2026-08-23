package com.ozodrukh.yandexadstest.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

val LocalDemoColors = staticCompositionLocalOf { LightAppTheme }

object DemoAppTheme {
    @Composable
    operator fun invoke(
        darkTheme: Boolean = isSystemInDarkTheme(),
        content: @Composable () -> Unit
    ) {
        val colorScheme = if (darkTheme) DarkColorSchemeSeed else LightColorSchemeSeed
        val appColors = if (darkTheme) DarkAppTheme else LightAppTheme
        val view = LocalView.current

        if (!view.isInEditMode) {
            SideEffect {
                val window = (view.context as? Activity)?.window ?: return@SideEffect
                window.statusBarColor = colorScheme.background.toArgb()
                window.navigationBarColor = colorScheme.background.toArgb()
                WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
                WindowCompat.getInsetsController(window, view).isAppearanceLightNavigationBars = !darkTheme
            }
        }

        CompositionLocalProvider(
            LocalDemoColors provides appColors,
            LocalDemoAppSpacing provides DemoAppSpacing(),
            LocalDemoAppTextRoles provides AppTextRoles,
            LocalDemoAppShapes provides DemoAppShapes(),
            LocalContentColor provides appColors.textPrimary,
        ) {
            MaterialTheme(
                colorScheme = colorScheme,
                typography = DemoAppTypography,
                content = content
            )
        }
    }

    val colors: DemoAppColors
        @Composable
        @ReadOnlyComposable
        get() = LocalDemoColors.current

    val spacing: DemoAppSpacing
        @Composable
        @ReadOnlyComposable
        get() = LocalDemoAppSpacing.current

    val textRoles: DemoAppTextRoles
        @Composable
        @ReadOnlyComposable
        get() = LocalDemoAppTextRoles.current

    val shapes: DemoAppShapes
        @Composable
        @ReadOnlyComposable
        get() = LocalDemoAppShapes.current
}
