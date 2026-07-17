package com.cleansoft.metroar.presentation.screens.history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cleansoft.metroar.domain.model.Measurement
import com.cleansoft.metroar.domain.usecase.DeleteMeasurementUseCase
import com.cleansoft.metroar.domain.usecase.GetMeasurementHistoryUseCase
import com.cleansoft.metroar.util.logging.Logger
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel para History Screen.
 * Gerencia lista de medições anteriores.
 */
@HiltViewModel
class HistoryViewModel @Inject constructor(
    private val getMeasurementHistoryUseCase: GetMeasurementHistoryUseCase,
    private val deleteMeasurementUseCase: DeleteMeasurementUseCase,
    private val logger: Logger
) : ViewModel() {

    private val _measurements = MutableStateFlow<List<Measurement>>(emptyList())
    val measurements: StateFlow<List<Measurement>> = _measurements.asStateFlow()

    init {
        loadMeasurements()
    }

    /**
     * Carrega o histórico de medições.
     */
    private fun loadMeasurements() {
        viewModelScope.launch {
            getMeasurementHistoryUseCase()
                .collect { measurements ->
                    _measurements.value = measurements
                    logger.info("HistoryViewModel", "Carregadas ${measurements.size} medições")
                }
        }
    }

    /**
     * Deleta uma medição pelo ID.
     */
    fun deleteMeasurement(id: String) {
        viewModelScope.launch {
            try {
                deleteMeasurementUseCase(id)
                logger.info("HistoryViewModel", "Medição deletada: $id")
            } catch (e: Exception) {
                logger.error("HistoryViewModel", "Erro ao deletar: ${e.message}", e)
            }
        }
    }
}
