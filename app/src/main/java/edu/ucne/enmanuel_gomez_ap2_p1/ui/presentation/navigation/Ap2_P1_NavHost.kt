package edu.ucne.enmanuel_gomez_ap2_p1.ui.presentation.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import edu.ucne.enmanuel_gomez_ap2_p1.ui.presentation.huacales.edit.EditEntradaHuacalScreen
import edu.ucne.enmanuel_gomez_ap2_p1.ui.presentation.huacales.list.ListEntradaHuacalScreen

@Composable
fun Ap2_P1_NavHost(
    nav: NavHostController,
) {
    NavHost(
        navController = nav,
        startDestination = Screen.ListEntradasHuacalesScreen,
        modifier = Modifier.fillMaxSize()
    )
    {
        // Entradas huacales
        composable<Screen.ListEntradasHuacalesScreen> {
            ListEntradaHuacalScreen(
                createEntrada = { nav.navigate(Screen.EditEntradaHuacalScreen(0)) },
                editEntrada = { nav.navigate(Screen.EditEntradaHuacalScreen(it)) }
            )
        }

        composable<Screen.EditEntradaHuacalScreen> { backStackEntry ->
            val args = backStackEntry.toRoute<Screen.EditEntradaHuacalScreen>()

            EditEntradaHuacalScreen(
                goBack = { nav.navigateUp() },
                entradaId = args.id,
            )
        }
    }
}