package com.cleansoft.metroar.data.repository

import com.cleansoft.metroar.data.local.datasource.LocalMeasurementDataSource
import com.cleansoft.metroar.data.mapper.MeasurementMapper
import com.cleansoft.metroar.domain.model.Measurement
import com.cleansoft.metroar.domain.repository.MeasurementRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

/**
 * Implementação concreta do MeasurementRepository.
 * Orquestra operações entre DataSources (local, remoto, etc).
 * Por enquanto, apenas usa datasource local.
 */
class MeasurementRepositoryImpl @Inject constructor(
    private val localDataSource: LocalMeasurementDataSource,
    private val mapper: MeasurementMapper
) : MeasurementRepository {

    override suspend fun saveMeasurement(measurement: Measurement) {
        val entity = mapper.domainToEntity(measurement)
        localDataSource.saveMeasurement(entity)
    }

    override fun getAllMeasurements(): Flow<List<Measurement>> {
        return localDataSource.getAllMeasurements()
            .map { entities -> mapper.entityListToDomain(entities) }
    }

    override suspend fun getMeasurementById(id: String): Measurement? {
        val entity = localDataSource.getMeasurementById(id)
        return entity?.let { mapper.entityToDomain(it) }
    }

    override suspend fun deleteMeasurement(id: String) {
        localDataSource.deleteMeasurement(id)
    }

    override suspend fun deleteAllMeasurements() {
        localDataSource.deleteAllMeasurements()
    }

    override suspend fun getMeasurementCount(): Int {
        return localDataSource.getMeasurementCount()
    }
}
