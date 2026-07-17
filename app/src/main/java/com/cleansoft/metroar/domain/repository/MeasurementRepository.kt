package com.cleansoft.metroar.domain.repository

import com.cleansoft.metroar.domain.model.Measurement
import kotlinx.coroutines.flow.Flow

/**
 * Interface (contrato) do repositório de medições.
 * Define operações que podem ser realizadas com medições.
 * A implementação fica na camada Data.
 */
interface MeasurementRepository {

    /**
     * Salva uma medição no banco de dados local.
     * @param measurement A medição a ser salva
     */
    suspend fun saveMeasurement(measurement: Measurement)

    /**
     * Recupera todas as medições ordenadas por timestamp (mais recentes primeiro).
     * Retorna um Flow que emite nova lista quando há mudanças.
     */
    fun getAllMeasurements(): Flow<List<Measurement>>

    /**
     * Recupera uma medição específica pelo ID.
     * @param id ID único da medição
     * @return A medição encontrada ou null se não existir
     */
    suspend fun getMeasurementById(id: String): Measurement?

    /**
     * Deleta uma medição pelo ID.
     * @param id ID único da medição
     */
    suspend fun deleteMeasurement(id: String)

    /**
     * Deleta todas as medições.
     */
    suspend fun deleteAllMeasurements()

    /**
     * Retorna a quantidade total de medições.
     */
    suspend fun getMeasurementCount(): Int
}
