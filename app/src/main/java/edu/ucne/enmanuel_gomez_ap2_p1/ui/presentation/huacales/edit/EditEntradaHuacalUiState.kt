package edu.ucne.enmanuel_gomez_ap2_p1.ui.presentation.huacales.edit

import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

data class EditEntradaHuacalUiState(
    val entradaId: Int? = null,
    val nombreCliente: String = "",
    val cantidad: String = "",
    val precio: String = "",
    val fecha: String = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")),    val errorNombreCliente: String? = null,
    val errorCantidad: String? = null,
    val errorPrecio: String? = null,
    val errorFecha: String? = null,
    val errorNombreClienteVacio: String? = null,
    val isSaving: Boolean = false,
    val isDeleting: Boolean = false,
    val isNew: Boolean = true,
    val saved: Boolean = false,
    val deleted: Boolean = false
)
