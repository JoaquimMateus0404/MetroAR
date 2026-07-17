package com.cleansoft.metroar.domain.model

import java.time.LocalDateTime

/**
 * Modelo de domínio que representa uma medição de distância/área.
 * Contém metadados sobre a medição realizada em AR.
 */
data class Measurement(
    val id: String,
    val startPoint: MeasurementPoint,
    val endPoint: MeasurementPoint,
    val distanceInCentimeters: Float,
    val distanceInMeters: Float,
    val surfaceType: SurfaceType,
    val timestamp: LocalDateTime,
    val notes: String = ""
)

/**
 * Representa um ponto no espaço 3D capturado durante a medição.
 * Utiliza coordenadas X, Y, Z do espaço AR.
 */
data class MeasurementPoint(
    val x: Float,
    val y: Float,
    val z: Float
) {
    /**
     * Calcula a distância entre este ponto e outro em centímetros.
     */
    fun distanceToCm(other: MeasurementPoint): Float {
        val dx = this.x - other.x
        val dy = this.y - other.y
        val dz = this.z - other.z
        return kotlin.math.sqrt((dx * dx + dy * dy + dz * dz).toDouble()).toFloat() * 100
    }

    /**
     * Calcula a distância entre este ponto e outro em metros.
     */
    fun distanceToMeters(other: MeasurementPoint): Float {
        return distanceToCm(other) / 100f
    }
}

/**
 * Tipo de superfície detectada no AR.
 * HORIZONTAL: Chão, mesa, etc.
 * VERTICAL: Parede, porta, etc.
 */
enum class SurfaceType {
    HORIZONTAL,
    VERTICAL,
    UNKNOWN
}
