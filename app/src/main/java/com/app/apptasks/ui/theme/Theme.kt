package com.app.apptasks.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val LightPrimary = Color(0xFF005AC1)
val LightBg = Color(0xFFF8F9FF)
val LightSurface = Color(0xFFFFFFFF)
val LightOnSurface = Color(0xFF191C1E)

val DarkPrimary = Color(0xFFADC6FF)
val DarkBg = Color(0xFF111318)
val DarkSurface = Color(0xFF1F2228)
val DarkOnSurface = Color(0xFFE2E2E6)

private val EsquemaOscuro = darkColorScheme(
    primary = DarkPrimary,
    onPrimary = Color(0xFF002E69),
    background = DarkBg,
    onBackground = DarkOnSurface,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    secondaryContainer = DarkSurface,
    onSecondaryContainer = DarkOnSurface
)

private val EsquemaClaro = lightColorScheme(
    primary = LightPrimary,
    onPrimary = Color(0xFFFFFFFF),
    background = LightBg,
    onBackground = LightOnSurface,
    surface = LightSurface,
    onSurface = LightOnSurface,
    secondaryContainer = Color(0xFFDDE2F1),
    onSecondaryContainer = Color(0xFF191C1E)
)

@Composable
fun AppTasksTheme(
    temaOscuro: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (temaOscuro) EsquemaOscuro else EsquemaClaro

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}