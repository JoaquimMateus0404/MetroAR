package com.cleansoft.metroar.presentation.screens.home

import androidx.lifecycle.ViewModel
import com.cleansoft.metroar.util.logging.Logger
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

/**
 * ViewModel para Home Screen.
 * Gerencia estado e lógica da tela inicial.
 */
@HiltViewModel
class HomeViewModel @Inject constructor(
    private val logger: Logger
) : ViewModel() {

    init {
        logger.info("HomeViewModel", "Inicializado")
    }

    /**
     * Callback quando usuário toca em "Medir".
     */
    fun onMeasureClicked() {
        logger.debug("HomeViewModel", "Navegando para Measurement")
    }

    /**
     * Callback quando usuário toca em "Histórico".
     */
    fun onHistoryClicked() {
        logger.debug("HomeViewModel", "Navegando para History")
    }

    /**
     * Callback quando usuário toca em "Configurações".
     */
    fun onSettingsClicked() {
        logger.debug("HomeViewModel", "Navegando para Settings")
    }
}
