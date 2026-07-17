package com.cleansoft.metroar.data.local.datasource

import com.cleansoft.metroar.data.local.database.MeasurementDao
import com.cleansoft.metroar.data.local.entity.MeasurementEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * DataSource Local que abstrai o acesso direto ao DAO.
 * Responsável por operações no banco de dados local.
 */
class LocalMeasurementDataSource @Inject constructor(
    private val measurementDao: MeasurementDao
) {

    /**
     * Insere uma medição no banco de dados.
     */
    suspend fun saveMeasurement(entity: MeasurementEntity) {
        measurementDao.insertMeasurement(entity)
    }

    /**
     * Recupera todas as medições.
     */
    fun getAllMeasurements(): Flow<List<MeasurementEntity>> {
        return measurementDao.getAllMeasurements()
    }

    /**
     * Recupera uma medição pelo ID.
     */
    suspend fun getMeasurementById(id: String): MeasurementEntity? {
        return measurementDao.getMeasurementById(id)
    }

    /**
     * Deleta uma medição pelo ID.
     */
    suspend fun deleteMeasurement(id: String) {
        measurementDao.deleteMeasurement(id)
    }

    /**
     * Deleta todas as medições.
     */
    suspend fun deleteAllMeasurements() {
        measurementDao.deleteAllMeasurements()
    }

    /**
     * Retorna a quantidade total de medições.
     */
    suspend fun getMeasurementCount(): Int {
        return measurementDao.getMeasurementCount()
    }
}
