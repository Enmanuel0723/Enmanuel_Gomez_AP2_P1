package edu.ucne.enmanuel_gomez_ap2_p1.ui.presentation.huacales.edit

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlin.Unit

@Composable
fun EditEntradaHuacalScreen(
    viewModel: EditEntradaHuacalViewModel = hiltViewModel(),
    goBack: () -> Unit,
    entradaId: Int
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    EditEntradaHuacalBody(
        state = state,
        onEvent = viewModel::onEvent,
        goBack = goBack
    )

    LaunchedEffect(entradaId) {
        viewModel.onEvent(EditEntradaHuacalUiEvent.Load(entradaId))
    }
}

@Composable
private fun EditEntradaHuacalBody(
    state: EditEntradaHuacalUiState,
    onEvent: (EditEntradaHuacalUiEvent) -> Unit,
    goBack: () -> Unit
) {
    Scaffold(
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("top_bar"),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { goBack() },
                    modifier = Modifier.testTag("back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                        contentDescription = null
                    )
                }
                Text(
                    text = "Entrada de huacal",
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleLarge
                )
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            // NOMBRE CLIENTE
            OutlinedTextField(
                value = state.nombreCliente,
                onValueChange = { onEvent(EditEntradaHuacalUiEvent.NombreClienteChange(it)) },
                label = { Text("Nombre del cliente") },
                isError = state.errorNombreCliente != null,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("input_nombres")
            )
            when {
                state.errorNombreCliente != null -> Text(
                    text = state.errorNombreCliente,
                    color = MaterialTheme.colorScheme.error
                )

                state.errorNombreClienteVacio != null -> Text(
                    text = state.errorNombreClienteVacio,
                    color = MaterialTheme.colorScheme.error
                )
            }
            Spacer(Modifier.height(12.dp))

            // CANTIDAD
            OutlinedTextField(
                value = state.cantidad,
                onValueChange = { onEvent(EditEntradaHuacalUiEvent.CantidadChange(it)) },
                label = { Text("Cantidad") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                isError = state.errorCantidad != null,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("input_cantidad")
            )
            if (state.errorCantidad != null) Text(
                state.errorCantidad,
                color = MaterialTheme.colorScheme.error
            )
            Spacer(Modifier.height(16.dp))

            // PRECIO
            OutlinedTextField(
                value = state.precio,
                onValueChange = { onEvent(EditEntradaHuacalUiEvent.PrecioChange(it)) },
                label = { Text("Precio") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                isError = state.errorPrecio != null,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("input_Precio")
            )
            if (state.errorCantidad != null) Text(
                state.errorCantidad,
                color = MaterialTheme.colorScheme.error
            )
            Spacer(Modifier.height(16.dp))
            Row {
                Button(
                    onClick = { onEvent(EditEntradaHuacalUiEvent.Save) },
                    enabled = !state.isSaving,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("btn_guardar")
                ) { Text("Guardar") }
                Spacer(Modifier.width(8.dp))
                if (state.entradaId != null) {
                    OutlinedButton(
                        onClick = { onEvent(EditEntradaHuacalUiEvent.Delete) },
                        enabled = !state.isDeleting,
                        modifier = Modifier.testTag("btn_eliminar")
                    ) { Text("Eliminar") }
                }
            }
        }
    }
}

@Preview
@Composable
private fun EditJugadorBodyPreview() {
    val state = EditEntradaHuacalUiState()
    MaterialTheme {
        EditEntradaHuacalBody(
            state = state,
            onEvent = {},
        ) {}
    }
}