package edu.ucne.enmanuel_gomez_ap2_p1.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import edu.ucne.enmanuel_gomez_ap2_p1.data.database.ParcialDb
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
object AppModule {
    @Provides
    @Singleton
    fun provideRegistroJugadoresDb(@ApplicationContext appContext: Context) =
        Room.databaseBuilder(
            appContext,
            ParcialDb::class.java,
            "RegistroJugadores.db"
        ).fallbackToDestructiveMigration()
            .build()

    @Provides
    @Singleton
    fun provideJugadorDao(parcialDb: ParcialDb) =
        parcialDb.EntradaHuacalDao()
}