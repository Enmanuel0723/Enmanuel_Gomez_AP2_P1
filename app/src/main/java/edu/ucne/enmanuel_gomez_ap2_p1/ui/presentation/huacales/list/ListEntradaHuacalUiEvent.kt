package edu.ucne.enmanuel_gomez_ap2_p1.ui.presentation.huacales.list

sealed interface ListEntradaHuacalUiEvent {
    data object Load: ListEntradaHuacalUiEvent
    data class LoadByNombre(val value: String): ListEntradaHuacalUiEvent
    data object CreateNew : ListEntradaHuacalUiEvent
    data class Edit(val id: Int) : ListEntradaHuacalUiEvent
    data class Delete(val id: Int): ListEntradaHuacalUiEvent
    data class ShowMessage(val message: String) : ListEntradaHuacalUiEvent
}