package edu.ucne.enmanuel_gomez_ap2_p1.ui.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Screen
{
    @Serializable
    data object ListEntradasHuacalesScreen : Screen()

    @Serializable
    data class EditEntradaHuacalScreen(val id: Int) : Screen()
}