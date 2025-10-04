// Theme.kt
package com.example.lab04.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

// 🎨 Definición de paletas de colores
private val DarkColorScheme = darkColorScheme(
    primary = Teal200,   // Turquesa
    secondary = Blue80   // Azul oscuro
)

private val LightColorScheme = lightColorScheme(
    primary = Teal200,   // Turquesa
    secondary = Blue40   // Azul más claro
)


// 🌙☀️ Tema principal de la app
@Composable
fun Lab04Theme(
    darkTheme: Boolean = isSystemInDarkTheme(), // Detecta si el sistema está en dark mode
    dynamicColor: Boolean = true, // Usa colores dinámicos si está disponible (Android 12+)
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        // Android 12 en adelante: aplica Material You (dinámico)
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        // Si no hay colores dinámicos, usa el esquema fijo
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
