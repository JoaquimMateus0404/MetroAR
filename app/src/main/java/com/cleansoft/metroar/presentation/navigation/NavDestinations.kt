package com.cleansoft.metroar.presentation.navigation

import kotlinx.serialization.Serializable

/**
 * Definições de rotas do aplicativo usando Kotlin Serialization.
 * Cada destino é uma classe Serializable que representa a rota.
 * Isso permite navegação type-safe com Jetpack Navigation Compose.
 */

/**
 * Rota inicial: Splash Screen
 */
@Serializable
object SplashDestination

/**
 * Rota para Home Screen
 */
@Serializable
object HomeDestination

/**
 * Rota para Measurement Screen (AR)
 */
@Serializable
object MeasurementDestination

/**
 * Rota para History Screen
 */
@Serializable
object HistoryDestination

/**
 * Rota para Settings Screen
 */
@Serializable
object SettingsDestination
