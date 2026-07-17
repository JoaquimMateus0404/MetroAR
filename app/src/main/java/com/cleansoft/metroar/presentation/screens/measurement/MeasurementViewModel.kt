package com.cleansoft.metroar.presentation.screens.measurement

import androidx.lifecycle.ViewModel
import com.cleansoft.metroar.domain.usecase.SaveMeasurementUseCase
import com.cleansoft.metroar.util.logging.Logger
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

/**
 * ViewModel para Measurement Screen (AR).
 * Gerencia estado de medição em tempo real.
 */
@HiltViewModel
class MeasurementViewModel @Inject constructor(
    private val saveMeasurementUseCase: SaveMeasurementUseCase,
    private val logger: Logger
) : ViewModel() {

    private val _uiState = MutableStateFlow<MeasurementUiState>(MeasurementUiState.Ready)
    val uiState: StateFlow<MeasurementUiState> = _uiState

    init {
        logger.info("MeasurementViewModel", "Inicializado")
    }

    /**
     * Iniciará quando usuário seleciona primeiro ponto.
     */
    fun onFirstPointSelected() {
        logger.debug("MeasurementViewModel", "Primeiro ponto selecionado")
        _uiState.value = MeasurementUiState.WaitingForSecondPoint
    }

    /**
     * Iniciará quando usuário seleciona segundo ponto.
     */
    fun onSecondPointSelected() {
        logger.debug("MeasurementViewModel", "Segundo ponto selecionado")
        _uiState.value = MeasurementUiState.MeasurementReady
    }
}

/**
 * Estados possíveis da tela de medição.
 */
sealed class MeasurementUiState {
    object Ready : MeasurementUiState()
    object WaitingForSecondPoint : MeasurementUiState()
    object MeasurementReady : MeasurementUiState()
    data class Error(val message: String) : MeasurementUiState()
}
