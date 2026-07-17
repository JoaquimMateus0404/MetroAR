package com.cleansoft.metroar.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.cleansoft.metroar.data.local.entity.MeasurementEntity

/**
 * Database abstrata Room que define o esquema do banco de dados local.
 * Aqui registramos as entidades e o DAO.
 */
@Database(
    entities = [MeasurementEntity::class],
    version = 1,
    exportSchema = false // Usar true em produção com migrations
)
abstract class MetroARDatabase : RoomDatabase() {

    /**
     * Retorna o DAO para operações com Measurements.
     */
    abstract fun measurementDao(): MeasurementDao

    companion object {
        private const val DATABASE_NAME = "metroar_db"

        @Volatile
        private var instance: MetroARDatabase? = null

        /**
         * Factory method para obter instância singleton do database.
         * Usa Double-checked locking pattern para thread safety.
         */
        fun getInstance(context: Context): MetroARDatabase {
            return instance ?: synchronized(this) {
                instance ?: buildDatabase(context).also { instance = it }
            }
        }

        private fun buildDatabase(context: Context): MetroARDatabase {
            return Room.databaseBuilder(
                context.applicationContext,
                MetroARDatabase::class.java,
                DATABASE_NAME
            )
                .fallbackToDestructiveMigration() // Destroi e recria em versão 1
                .build()
        }
    }
}
