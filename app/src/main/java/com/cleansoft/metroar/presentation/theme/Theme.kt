package com.cleansoft.metroar.presentation.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

/**
 * Tema Material 3 do aplicativo MetroAR.
 * Suporta tema claro, escuro e dinâmico (Android 12+).
 *
 * @param darkTheme Se true, usa tema escuro. Caso contrário, usa sistema.
 * @param dynamicColor Se true e Android 12+, usa cores dinâmicas do wallpaper.
 * @param content O conteúdo a ser renderizado com o tema.
 */
@Composable
fun MetroARTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    // Seleciona esquema de cores baseado em preferências
    val colorScheme = when {
        // Android 12+ com cor dinâmica ativada
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context)
            else dynamicLightColorScheme(context)
        }
        // Tema escuro customizado
        darkTheme -> DarkColorScheme
        // Tema claro customizado
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = MetroARTypography,
        content = content
    )
}
