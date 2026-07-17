package com.cleansoft.metroar.data.mapper

import com.cleansoft.metroar.data.local.entity.MeasurementEntity
import com.cleansoft.metroar.domain.model.Measurement
import com.cleansoft.metroar.domain.model.MeasurementPoint
import com.cleansoft.metroar.domain.model.SurfaceType
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId

/**
 * Mapper que converte entre MeasurementEntity (camada Data) e Measurement (camada Domain).
 * Responsável por transformar dados do banco em modelos de negócio e vice-versa.
 */
object MeasurementMapper {

    /**
     * Converte MeasurementEntity (da BD) para Measurement (domínio).
     */
    fun entityToDomain(entity: MeasurementEntity): Measurement {
        return Measurement(
            id = entity.id,
            startPoint = MeasurementPoint(
                x = entity.startPointX,
                y = entity.startPointY,
                z = entity.startPointZ
            ),
            endPoint = MeasurementPoint(
                x = entity.endPointX,
                y = entity.endPointY,
                z = entity.endPointZ
            ),
            distanceInCentimeters = entity.distanceInCentimeters,
            distanceInMeters = entity.distanceInMeters,
            surfaceType = parseSurfaceType(entity.surfaceType),
            timestamp = Instant.ofEpochMilli(entity.timestamp)
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime(),
            notes = entity.notes
        )
    }

    /**
     * Converte Measurement (domínio) para MeasurementEntity (BD).
     */
    fun domainToEntity(measurement: Measurement): MeasurementEntity {
        return MeasurementEntity(
            id = measurement.id,
            startPointX = measurement.startPoint.x,
            startPointY = measurement.startPoint.y,
            startPointZ = measurement.startPoint.z,
            endPointX = measurement.endPoint.x,
            endPointY = measurement.endPoint.y,
            endPointZ = measurement.endPoint.z,
            distanceInCentimeters = measurement.distanceInCentimeters,
            distanceInMeters = measurement.distanceInMeters,
            surfaceType = measurement.surfaceType.name,
            timestamp = measurement.timestamp
                .atZone(ZoneId.systemDefault())
                .toInstant()
                .toEpochMilli(),
            notes = measurement.notes
        )
    }

    /**
     * Converte lista de entities para lista de domain models.
     */
    fun entityListToDomain(entities: List<MeasurementEntity>): List<Measurement> {
        return entities.map { entityToDomain(it) }
    }

    /**
     * Helper para parsear string do banco em enum SurfaceType.
     */
    private fun parseSurfaceType(value: String): SurfaceType {
        return try {
            SurfaceType.valueOf(value)
        } catch (e: IllegalArgumentException) {
            SurfaceType.UNKNOWN
        }
    }
}
