package com.cleansoft.metroar.domain.usecase

import com.cleansoft.metroar.domain.model.Measurement
import com.cleansoft.metroar.domain.repository.MeasurementRepository
import javax.inject.Inject

/**
 * UseCase para salvar uma medição no banco de dados.
 * Encapsula a lógica de negócio para persistência de medições.
 */
class SaveMeasurementUseCase @Inject constructor(
    private val repository: MeasurementRepository
) {
    /**
     * Executa o caso de uso.
     * @param measurement A medição a ser salva
     */
    suspend operator fun invoke(measurement: Measurement) {
        repository.saveMeasurement(measurement)
    }
}

/**
 * UseCase para recuperar o histórico de medições.
 * Retorna um Flow para reatividade com mudanças no banco.
 */
class GetMeasurementHistoryUseCase @Inject constructor(
    private val repository: MeasurementRepository
) {
    /**
     * Executa o caso de uso.
     * @return Flow<List<Measurement>> com todas as medições
     */
    operator fun invoke() = repository.getAllMeasurements()
}

/**
 * UseCase para deletar uma medição específica.
 */
class DeleteMeasurementUseCase @Inject constructor(
    private val repository: MeasurementRepository
) {
    /**
     * Executa o caso de uso.
     * @param id ID da medição a deletar
     */
    suspend operator fun invoke(id: String) {
        repository.deleteMeasurement(id)
    }
}

/**
 * UseCase para recuperar uma medição pelo ID.
 */
class GetMeasurementByIdUseCase @Inject constructor(
    private val repository: MeasurementRepository
) {
    /**
     * Executa o caso de uso.
     * @param id ID da medição a recuperar
     * @return Measurement ou null se não encontrada
     */
    suspend operator fun invoke(id: String): Measurement? {
        return repository.getMeasurementById(id)
    }
}

/**
 * UseCase para obter a contagem total de medições.
 * Útil para validações e estatísticas.
 */
class GetMeasurementCountUseCase @Inject constructor(
    private val repository: MeasurementRepository
) {
    /**
     * Executa o caso de uso.
     * @return Quantidade total de medições
     */
    suspend operator fun invoke(): Int {
        return repository.getMeasurementCount()
    }
}
