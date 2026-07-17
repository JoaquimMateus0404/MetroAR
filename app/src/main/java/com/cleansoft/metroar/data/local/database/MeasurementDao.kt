package com.cleansoft.metroar.data.local.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.cleansoft.metroar.data.local.entity.MeasurementEntity
import kotlinx.coroutines.flow.Flow

/**
 * DAO (Data Access Object) para operações com a tabela de Measurements.
 * Room gera automaticamente a implementação deste interface.
 */
@Dao
interface MeasurementDao {

    /**
     * Insere uma nova medição. Se já existir (mesmo ID), substitui.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMeasurement(measurement: MeasurementEntity)

    /**
     * Atualiza uma medição existente.
     */
    @Update
    suspend fun updateMeasurement(measurement: MeasurementEntity)

    /**
     * Recupera todas as medições ordenadas por timestamp (descendente = mais recentes primeiro).
     * Retorna Flow para reatividade com Coroutines.
     */
    @Query("SELECT * FROM measurements ORDER BY timestamp DESC")
    fun getAllMeasurements(): Flow<List<MeasurementEntity>>

    /**
     * Recupera uma medição específica pelo ID.
     */
    @Query("SELECT * FROM measurements WHERE id = :id LIMIT 1")
    suspend fun getMeasurementById(id: String): MeasurementEntity?

    /**
     * Deleta uma medição pelo ID.
     */
    @Query("DELETE FROM measurements WHERE id = :id")
    suspend fun deleteMeasurement(id: String)

    /**
     * Deleta todas as medições.
     */
    @Query("DELETE FROM measurements")
    suspend fun deleteAllMeasurements()

    /**
     * Retorna a quantidade total de medições.
     */
    @Query("SELECT COUNT(*) FROM measurements")
    suspend fun getMeasurementCount(): Int
}
