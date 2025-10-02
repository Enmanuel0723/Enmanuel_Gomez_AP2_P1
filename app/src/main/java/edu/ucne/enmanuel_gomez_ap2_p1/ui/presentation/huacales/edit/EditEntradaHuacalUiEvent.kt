package edu.ucne.enmanuel_gomez_ap2_p1.ui.presentation.huacales.edit

sealed interface EditEntradaHuacalUiEvent {
    data class Load(val id: Int): EditEntradaHuacalUiEvent
    data class NombreClienteChange(val value: String): EditEntradaHuacalUiEvent
    data class CantidadChange(val value: String): EditEntradaHuacalUiEvent
    data class PrecioChange(val value: String): EditEntradaHuacalUiEvent
    data class FechaChange(val value: String): EditEntradaHuacalUiEvent
    data object Save: EditEntradaHuacalUiEvent
    data object Delete: EditEntradaHuacalUiEvent
}