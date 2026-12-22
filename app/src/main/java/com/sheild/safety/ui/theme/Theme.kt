package com.sheild.safety.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val SheildColorScheme = lightColorScheme(
    primary = SheildBurgundy,
    secondary = SheildRose,
    tertiary = SheildMuted,
    background = SheildBackground,
    surface = SheildWhite,
    onPrimary = SheildWhite,
    onSecondary = SheildDarkText,
    onBackground = SheildDarkText,
    onSurface = SheildDarkText
)

@Composable
fun SheildTheme(
    content: @Composable () -> Unit
) {
    val view = LocalView.current

    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window

            window.statusBarColor = SheildBackground.toArgb()

            WindowCompat.getInsetsController(window, view)
                .isAppearanceLightStatusBars = true
        }
    }

    MaterialTheme(
        colorScheme = SheildColorScheme,
        typography = Typography,
        content = content
    )
}
