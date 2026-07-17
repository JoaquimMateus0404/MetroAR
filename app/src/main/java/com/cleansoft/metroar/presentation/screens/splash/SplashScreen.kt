package com.cleansoft.metroar.presentation.screens.splash

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.cleansoft.metroar.presentation.theme.Dimensions

/**
 * Splash Screen - Tela de carregamento inicial.
 * Exibe animação de progresso enquanto valida o app.
 *
 * @param onNavigateToHome Callback para navegar para Home quando pronto
 * @param onFinish Callback opcional para quando deve encerrar
 */
@Composable
fun SplashScreen(
    onNavigateToHome: () -> Unit,
    onFinish: () -> Unit = {},
    viewModel: SplashViewModel = hiltViewModel()
) {
    val uiState = viewModel.uiState.collectAsState()

    // Efeito para navegar quando loading termina
    LaunchedEffect(uiState.value) {
        when (uiState.value) {
            is SplashUiState.Success -> {
                onNavigateToHome()
            }
            is SplashUiState.Error -> {
                // Em caso de erro, também navega (tratamento básico)
                onNavigateToHome()
            }
            SplashUiState.Loading -> {} // Continua carregando
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.primary),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center
        ) {
            // Logo/Ícone
            Text(
                text = "📐",
                style = MaterialTheme.typography.displayLarge,
                modifier = Modifier.size(100.dp)
            )

            // Espaçamento
            androidx.compose.foundation.layout.Spacer(
                modifier = Modifier.size(Dimensions.large)
            )

            // Título
            Text(
                text = "MetroAR",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onPrimary
            )

            // Espaçamento
            androidx.compose.foundation.layout.Spacer(
                modifier = Modifier.size(Dimensions.extraLarge)
            )

            // Loading indicator
            CircularProgressIndicator(
                modifier = Modifier.size(50.dp),
                color = MaterialTheme.colorScheme.onPrimary,
                strokeWidth = 4.dp
            )

            // Espaçamento
            androidx.compose.foundation.layout.Spacer(
                modifier = Modifier.size(Dimensions.large)
            )

            // Mensagem de status
            when (uiState.value) {
                is SplashUiState.Loading -> {
                    Text(
                        text = "Inicializando...",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimary,
                        textAlign = TextAlign.Center
                    )
                }
                is SplashUiState.Error -> {
                    Text(
                        text = "Erro ao inicializar",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimary,
                        textAlign = TextAlign.Center
                    )
                }
                else -> {}
            }
        }
    }
}
