package com.cleansoft.metroar.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDateTime

/**
 * Entidade Room que representa uma medição no banco de dados local.
 * Esta classe mapeia diretamente para a tabela "measurements" no SQLite.
 */
@Entity(tableName = "measurements")
data class MeasurementEntity(
    @PrimaryKey
    val id: String,
    val startPointX: Float,
    val startPointY: Float,
    val startPointZ: Float,
    val endPointX: Float,
    val endPointY: Float,
    val endPointZ: Float,
    val distanceInCentimeters: Float,
    val distanceInMeters: Float,
    val surfaceType: String, // Será "HORIZONTAL", "VERTICAL" ou "UNKNOWN"
    val timestamp: Long, // Milissegundos desde epoch
    val notes: String = ""
)
