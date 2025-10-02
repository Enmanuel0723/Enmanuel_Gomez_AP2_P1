package edu.ucne.enmanuel_gomez_ap2_p1.ui.presentation.huacales.edit

data class EditEntradaHuacalUiState(
    val entradaId: Int? = null,
    val nombreCliente: String = "",
    val cantidad: String = "",
    val precio: String = "",
    val fecha: String = "",
    val errorNombreCliente: String? = null,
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
