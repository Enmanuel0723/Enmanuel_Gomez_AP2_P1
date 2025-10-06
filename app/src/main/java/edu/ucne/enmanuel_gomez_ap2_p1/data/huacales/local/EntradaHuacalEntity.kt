package edu.ucne.enmanuel_gomez_ap2_p1.data.huacales.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate

@Entity(tableName = "entrada_huacales")
data class EntradaHuacalEntity(
    @PrimaryKey(autoGenerate = true)
    val entradaId: Int = 0,
    val nombreCliente: String = "",
    val cantidad: Int = 0,
    val precio: Double = 0.0,
    val fecha: String = LocalDate.now().toString(),
)
