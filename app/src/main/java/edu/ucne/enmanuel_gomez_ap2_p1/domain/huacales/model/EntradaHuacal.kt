package edu.ucne.enmanuel_gomez_ap2_p1.domain.huacales.model

import androidx.room.PrimaryKey

data class EntradaHuacal(
    val entradaId: Int = 0,
    val nombreCliente: String,
    val cantidad: Int,
    val precio: Double ,
    val fecha: String,
)