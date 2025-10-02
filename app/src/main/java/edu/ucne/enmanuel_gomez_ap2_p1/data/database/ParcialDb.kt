package edu.ucne.enmanuel_gomez_ap2_p1.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import edu.ucne.enmanuel_gomez_ap2_p1.data.huacales.local.EntradaHuacalDao
import edu.ucne.enmanuel_gomez_ap2_p1.data.huacales.local.EntradaHuacalEntity

@Database(
    entities = [
        EntradaHuacalEntity::class,
    ],
    version = 1,
    exportSchema = false
)
abstract class ParcialDb : RoomDatabase() {
    abstract fun EntradaHuacalDao(): EntradaHuacalDao
}