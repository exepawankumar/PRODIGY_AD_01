package com.example.calculator.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFFFB74D),          // Operators
    onPrimary = Color.Black,

    secondary = Color(0xFF2C2C2C),        // Number buttons
    onSecondary = Color.White,

    tertiary = Color(0xFF3A3A3A),         // AC, DEL, %

    background = Color(0xFF121212),
    onBackground = Color.White,

    surface = Color(0xFF1E1E1E),
    onSurface = Color.White,

    surfaceVariant = Color(0xFF333333),
    onSurfaceVariant = Color(0xFFBDBDBD)
)
private val LightColorScheme = lightColorScheme(
    primary = Color(0xFFFF9800),          // Operators (+ - × ÷ =)
    onPrimary = Color.White,

    secondary = Color(0xFFF5F5F5),        // Number buttons
    onSecondary = Color(0xFF212121),

    tertiary = Color(0xFFEAEAEA),         // AC, DEL, %

    background = Color(0xFFFFFFFF),
    onBackground = Color(0xFF121212),

    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF121212),

    surfaceVariant = Color(0xFFEAEAEA),
    onSurfaceVariant = Color(0xFF757575)
)

@Composable
fun CalculatorTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}