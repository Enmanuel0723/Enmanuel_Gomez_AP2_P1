package edu.ucne.enmanuel_gomez_ap2_p1.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import edu.ucne.enmanuel_gomez_ap2_p1.data.huacales.repository.EntradaHuacalRepositoryImpl
import edu.ucne.enmanuel_gomez_ap2_p1.domain.huacales.repository.EntradaHuacalRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindEntradaHuacalRepository(
        jugadorRepositoryImpl: EntradaHuacalRepositoryImpl
    ): EntradaHuacalRepository
}