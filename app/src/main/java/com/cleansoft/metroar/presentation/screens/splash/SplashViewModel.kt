package com.cleansoft.metroar.presentation.screens.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cleansoft.metroar.domain.usecase.GetMeasurementCountUseCase
import com.cleansoft.metroar.util.logging.Logger
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel para Splash Screen.
 * Responsável por validações iniciais (ARCore, permissões, etc).
 * Após completar, navega para Home.
 */
@HiltViewModel
class SplashViewModel @Inject constructor(
    private val getMeasurementCountUseCase: GetMeasurementCountUseCase,
    private val logger: Logger
) : ViewModel() {

    private val _uiState = MutableStateFlow<SplashUiState>(SplashUiState.Loading)
    val uiState: StateFlow<SplashUiState> = _uiState

    init {
        initializeSplash()
    }

    /**
     * Inicializa o splash screen com validações.
     */
    private fun initializeSplash() {
        viewModelScope.launch {
            try {
                // Simula carregamento inicial
                delay(2000)
                
                // Valida banco de dados
                val count = getMeasurementCountUseCase()
                logger.info("Splash", "Medições no banco: $count")
                
                // Pronto para navegar
                _uiState.value = SplashUiState.Success
            } catch (e: Exception) {
                logger.error("Splash", "Erro ao inicializar: ${e.message}", e)
                _uiState.value = SplashUiState.Error(e.message ?: "Erro desconhecido")
            }
        }
    }
}

/**
 * Estado possível do Splash Screen.
 */
sealed class SplashUiState {
    object Loading : SplashUiState()
    object Success : SplashUiState()
    data class Error(val message: String) : SplashUiState()
}
