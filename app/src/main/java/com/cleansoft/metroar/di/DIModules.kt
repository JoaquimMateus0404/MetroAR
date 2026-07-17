package com.cleansoft.metroar.di

import android.content.Context
import com.cleansoft.metroar.data.local.database.MetroARDatabase
import com.cleansoft.metroar.data.local.database.MeasurementDao
import com.cleansoft.metroar.data.local.datasource.LocalMeasurementDataSource
import com.cleansoft.metroar.data.mapper.MeasurementMapper
import com.cleansoft.metroar.data.repository.MeasurementRepositoryImpl
import com.cleansoft.metroar.domain.repository.MeasurementRepository
import com.cleansoft.metroar.domain.usecase.DeleteMeasurementUseCase
import com.cleansoft.metroar.domain.usecase.GetMeasurementByIdUseCase
import com.cleansoft.metroar.domain.usecase.GetMeasurementCountUseCase
import com.cleansoft.metroar.domain.usecase.GetMeasurementHistoryUseCase
import com.cleansoft.metroar.domain.usecase.SaveMeasurementUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Módulo Hilt que fornece dependências de Database.
 * Define como criar e fornecer instâncias do MetroARDatabase.
 */
@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    /**
     * Fornece instância singleton do MetroARDatabase.
     */
    @Singleton
    @Provides
    fun provideMetroARDatabase(
        @ApplicationContext context: Context
    ): MetroARDatabase {
        return MetroARDatabase.getInstance(context)
    }

    /**
     * Fornece o DAO a partir do database.
     */
    @Provides
    fun provideMeasurementDao(database: MetroARDatabase): MeasurementDao {
        return database.measurementDao()
    }
}

/**
 * Módulo Hilt que fornece dependências de Repositórios.
 * Define como criar e fornecer instâncias dos repositórios.
 */
@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    /**
     * Fornece instância do Mapper (objeto singleton).
     */
    @Provides
    fun provideMeasurementMapper(): MeasurementMapper {
        return MeasurementMapper
    }

    /**
     * Fornece instância singleton do LocalMeasurementDataSource.
     */
    @Singleton
    @Provides
    fun provideLocalMeasurementDataSource(
        dao: MeasurementDao
    ): LocalMeasurementDataSource {
        return LocalMeasurementDataSource(dao)
    }

    /**
     * Fornece a implementação do MeasurementRepository.
     * Bind interface para implementação.
     */
    @Singleton
    @Provides
    fun provideMeasurementRepository(
        localDataSource: LocalMeasurementDataSource,
        mapper: MeasurementMapper
    ): MeasurementRepository {
        return MeasurementRepositoryImpl(localDataSource, mapper)
    }
}

/**
 * Módulo Hilt que fornece UseCases.
 */
@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    fun provideSaveMeasurementUseCase(
        repository: MeasurementRepository
    ): SaveMeasurementUseCase {
        return SaveMeasurementUseCase(repository)
    }

    @Provides
    fun provideGetMeasurementHistoryUseCase(
        repository: MeasurementRepository
    ): GetMeasurementHistoryUseCase {
        return GetMeasurementHistoryUseCase(repository)
    }

    @Provides
    fun provideDeleteMeasurementUseCase(
        repository: MeasurementRepository
    ): DeleteMeasurementUseCase {
        return DeleteMeasurementUseCase(repository)
    }

    @Provides
    fun provideGetMeasurementByIdUseCase(
        repository: MeasurementRepository
    ): GetMeasurementByIdUseCase {
        return GetMeasurementByIdUseCase(repository)
    }

    @Provides
    fun provideGetMeasurementCountUseCase(
        repository: MeasurementRepository
    ): GetMeasurementCountUseCase {
        return GetMeasurementCountUseCase(repository)
    }
}
