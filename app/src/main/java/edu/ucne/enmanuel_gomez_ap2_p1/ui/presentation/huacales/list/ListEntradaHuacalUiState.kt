package edu.ucne.enmanuel_gomez_ap2_p1.ui.presentation.huacales.list

import edu.ucne.enmanuel_gomez_ap2_p1.domain.huacales.model.EntradaHuacal

data class ListEntradaHuacalUiState(
    val isLoading: Boolean = false,
    val listaEntradasHuacales: List<EntradaHuacal> = emptyList(),
    val message: String? = null,
    val navigateToCreate: Boolean = false,
    val navigateToEditId: Int? = null
)
