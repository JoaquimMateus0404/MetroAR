package com.cleansoft.metroar.presentation.theme

import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.ui.graphics.Color

/**
 * Cores customizadas para o tema claro do aplicativo.
 */
private val LightPrimaryColor = Color(0xFF1976D2) // Azul vibrante
private val LightOnPrimaryColor = Color(0xFFFFFFFF)
private val LightPrimaryContainerColor = Color(0xFFD7E8FF)
private val LightOnPrimaryContainerColor = Color(0xFF001A41)

private val LightSecondaryColor = Color(0xFF00BCD4) // Ciano
private val LightOnSecondaryColor = Color(0xFFFFFFFF)
private val LightSecondaryContainerColor = Color(0xFFB2EBF2)
private val LightOnSecondaryContainerColor = Color(0xFF00363F)

private val LightTertiaryColor = Color(0xFF4CAF50) // Verde
private val LightOnTertiaryColor = Color(0xFFFFFFFF)
private val LightTertiaryContainerColor = Color(0xFFC8E6C9)
private val LightOnTertiaryContainerColor = Color(0xFF1B5E20)

private val LightErrorColor = Color(0xFFB3261E)
private val LightOnErrorColor = Color(0xFFFFFFFF)

private val LightBackgroundColor = Color(0xFFFEFEFE)
private val LightOnBackgroundColor = Color(0xFF1C1B1F)

private val LightSurfaceColor = Color(0xFFFEFEFE)
private val LightOnSurfaceColor = Color(0xFF1C1B1F)

private val LightOutlineColor = Color(0xFF79747E)

/**
 * Cores customizadas para o tema escuro do aplicativo.
 */
private val DarkPrimaryColor = Color(0xFF90CAF9) // Azul claro
private val DarkOnPrimaryColor = Color(0xFF002E6D)
private val DarkPrimaryContainerColor = Color(0xFF1B4299)
private val DarkOnPrimaryContainerColor = Color(0xFFD7E8FF)

private val DarkSecondaryColor = Color(0xFF80DEEA) // Ciano claro
private val DarkOnSecondaryColor = Color(0xFF003D44)
private val DarkSecondaryContainerColor = Color(0xFF00565F)
private val DarkOnSecondaryContainerColor = Color(0xFFB2EBF2)

private val DarkTertiaryColor = Color(0xFFA5D6A7) // Verde claro
private val DarkOnTertiaryColor = Color(0xFF1B5E20)
private val DarkTertiaryContainerColor = Color(0xFF2E7D32)
private val DarkOnTertiaryContainerColor = Color(0xFFC8E6C9)

private val DarkErrorColor = Color(0xFFF2B8B5)
private val DarkOnErrorColor = Color(0xFF601410)

private val DarkBackgroundColor = Color(0xFF121212)
private val DarkOnBackgroundColor = Color(0xFFE6E1E6)

private val DarkSurfaceColor = Color(0xFF1C1B1F)
private val DarkOnSurfaceColor = Color(0xFFE6E1E6)

private val DarkOutlineColor = Color(0xFF938F99)

/**
 * Esquema de cores para tema claro.
 */
val LightColorScheme = lightColorScheme(
    primary = LightPrimaryColor,
    onPrimary = LightOnPrimaryColor,
    primaryContainer = LightPrimaryContainerColor,
    onPrimaryContainer = LightOnPrimaryContainerColor,
    secondary = LightSecondaryColor,
    onSecondary = LightOnSecondaryColor,
    secondaryContainer = LightSecondaryContainerColor,
    onSecondaryContainer = LightOnSecondaryContainerColor,
    tertiary = LightTertiaryColor,
    onTertiary = LightOnTertiaryColor,
    tertiaryContainer = LightTertiaryContainerColor,
    onTertiaryContainer = LightOnTertiaryContainerColor,
    error = LightErrorColor,
    onError = LightOnErrorColor,
    background = LightBackgroundColor,
    onBackground = LightOnBackgroundColor,
    surface = LightSurfaceColor,
    onSurface = LightOnSurfaceColor,
    outline = LightOutlineColor
)

/**
 * Esquema de cores para tema escuro.
 */
val DarkColorScheme = darkColorScheme(
    primary = DarkPrimaryColor,
    onPrimary = DarkOnPrimaryColor,
    primaryContainer = DarkPrimaryContainerColor,
    onPrimaryContainer = DarkOnPrimaryContainerColor,
    secondary = DarkSecondaryColor,
    onSecondary = DarkOnSecondaryColor,
    secondaryContainer = DarkSecondaryContainerColor,
    onSecondaryContainer = DarkOnSecondaryContainerColor,
    tertiary = DarkTertiaryColor,
    onTertiary = DarkOnTertiaryColor,
    tertiaryContainer = DarkTertiaryContainerColor,
    onTertiaryContainer = DarkOnTertiaryContainerColor,
    error = DarkErrorColor,
    onError = DarkOnErrorColor,
    background = DarkBackgroundColor,
    onBackground = DarkOnBackgroundColor,
    surface = DarkSurfaceColor,
    onSurface = DarkOnSurfaceColor,
    outline = DarkOutlineColor
)
