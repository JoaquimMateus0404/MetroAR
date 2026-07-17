package com.cleansoft.metroar.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.cleansoft.metroar.presentation.screens.history.HistoryScreen
import com.cleansoft.metroar.presentation.screens.home.HomeScreen
import com.cleansoft.metroar.presentation.screens.measurement.MeasurementScreen
import com.cleansoft.metroar.presentation.screens.settings.SettingsScreen
import com.cleansoft.metroar.presentation.screens.splash.SplashScreen
import kotlin.reflect.typeOf

/**
 * Grafo de navegação do aplicativo.
 * Define todos os destinos e as transições entre eles.
 *
 * @param navController Controller responsável pela navegação
 * @param onFinish Callback invocado quando deve sair do app (após splash)
 */
@Composable
fun NavGraph(
    navController: NavHostController,
    onFinish: () -> Unit = {}
) {
    NavHost(
        navController = navController,
        startDestination = SplashDestination,
        typeMap = mapOf(
            typeOf<SplashDestination>() to androidx.navigation.NavType.SerializableType(SplashDestination::class.java),
            typeOf<HomeDestination>() to androidx.navigation.NavType.SerializableType(HomeDestination::class.java),
            typeOf<MeasurementDestination>() to androidx.navigation.NavType.SerializableType(MeasurementDestination::class.java),
            typeOf<HistoryDestination>() to androidx.navigation.NavType.SerializableType(HistoryDestination::class.java),
            typeOf<SettingsDestination>() to androidx.navigation.NavType.SerializableType(SettingsDestination::class.java)
        )
    ) {
        /**
         * Splash Screen - Primeira tela ao iniciar o app.
         * Após completar, navega para Home.
         */
        composable<SplashDestination> {
            SplashScreen(
                onNavigateToHome = {
                    navController.navigate(HomeDestination) {
                        popUpTo(SplashDestination) { inclusive = true }
                    }
                },
                onFinish = onFinish
            )
        }

        /**
         * Home Screen - Menu principal com opções de ação.
         */
        composable<HomeDestination> {
            HomeScreen(
                onNavigateToMeasurement = {
                    navController.navigate(MeasurementDestination)
                },
                onNavigateToHistory = {
                    navController.navigate(HistoryDestination)
                },
                onNavigateToSettings = {
                    navController.navigate(SettingsDestination)
                }
            )
        }

        /**
         * Measurement Screen - Tela principal com AR.
         */
        composable<MeasurementDestination> {
            MeasurementScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        /**
         * History Screen - Lista de medições anteriores.
         */
        composable<HistoryDestination> {
            HistoryScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        /**
         * Settings Screen - Configurações do aplicativo.
         */
        composable<SettingsDestination> {
            SettingsScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
