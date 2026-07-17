package com.cleansoft.metroar.presentation.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Straighten
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.cleansoft.metroar.presentation.theme.Dimensions

/**
 * Home Screen - Menu principal do aplicativo.
 * Apresenta opções para iniciar medição, ver histórico ou acessar configurações.
 *
 * @param onNavigateToMeasurement Callback para iniciar medição
 * @param onNavigateToHistory Callback para ver histórico
 * @param onNavigateToSettings Callback para acessar configurações
 */
@Composable
fun HomeScreen(
    onNavigateToMeasurement: () -> Unit,
    onNavigateToHistory: () -> Unit,
    onNavigateToSettings: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("MetroAR") }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(Dimensions.large),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = androidx.compose.foundation.alignment.CenterHorizontally
        ) {
            // Título
            Text(
                text = "Bem-vindo ao MetroAR",
                style = MaterialTheme.typography.headlineMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(Dimensions.extraLarge))

            // Descrição
            Text(
                text = "Meça distâncias, larguras e alturas usando Realidade Aumentada",
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = Dimensions.medium),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(Dimensions.huge))

            // Botão Medir
            Button(
                onClick = {
                    viewModel.onMeasureClicked()
                    onNavigateToMeasurement()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(Dimensions.buttonHeight + 8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Straighten,
                    contentDescription = "Medir",
                    modifier = Modifier.padding(end = Dimensions.medium)
                )
                Text("Iniciar Medição")
            }

            Spacer(modifier = Modifier.height(Dimensions.large))

            // Botão Histórico
            Button(
                onClick = {
                    viewModel.onHistoryClicked()
                    onNavigateToHistory()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(Dimensions.buttonHeight + 8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.History,
                    contentDescription = "Histórico",
                    modifier = Modifier.padding(end = Dimensions.medium)
                )
                Text("Histórico de Medições")
            }

            Spacer(modifier = Modifier.height(Dimensions.large))

            // Botão Configurações
            Button(
                onClick = {
                    viewModel.onSettingsClicked()
                    onNavigateToSettings()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(Dimensions.buttonHeight + 8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Settings,
                    contentDescription = "Configurações",
                    modifier = Modifier.padding(end = Dimensions.medium)
                )
                Text("Configurações")
            }
        }
    }
}
