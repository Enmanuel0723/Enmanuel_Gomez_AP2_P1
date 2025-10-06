package edu.ucne.enmanuel_gomez_ap2_p1.ui.presentation.huacales.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material3.*
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import edu.ucne.enmanuel_gomez_ap2_p1.domain.huacales.model.EntradaHuacal

@Composable
fun ListEntradaHuacalScreen(
    viewModel: ListEntradaHuacalViewModel = hiltViewModel(),
    createEntrada: () -> Unit,
    editEntrada: (Int) -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    ListEntradaHuacalBody(
        state = state,
        onEvent = viewModel::onEvent,
        createEntrada = createEntrada,
        editEntrada = editEntrada
    )
}

@Composable
fun ListEntradaHuacalBody(
    state: ListEntradaHuacalUiState,
    onEvent: (ListEntradaHuacalUiEvent) -> Unit,
    createEntrada: () -> Unit,
    editEntrada: (Int) -> Unit
) {
    var filterByCliente by remember { mutableStateOf(false) }
    var searchText by remember { mutableStateOf(TextFieldValue("")) }

    Scaffold(
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Entradas Huacales",
                    style = MaterialTheme.typography.titleLarge
                )
            }
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                onEvent(ListEntradaHuacalUiEvent.CreateNew)
                createEntrada()
            }) {
                Icon(Icons.Filled.Add, contentDescription = "Agregar")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            // Checkbox filtrar por cliente
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Checkbox(
                    checked = filterByCliente,
                    onCheckedChange = {
                        filterByCliente = it
                        if (!it) {
                            // si se desactiva, recargamos todo
                            onEvent(ListEntradaHuacalUiEvent.Load)
                        }
                    }
                )
                Text(text = "Filtrar por cliente")
            }

            // Barra de búsqueda cuando está activo el filtro
            if (filterByCliente) {
                OutlinedTextField(
                    value = searchText,
                    onValueChange = {
                        searchText = it
                        onEvent(ListEntradaHuacalUiEvent.LoadByNombre(it.text))
                    },
                    label = { Text("Buscar cliente...") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                )
            }

            // Lista de entradas
            if (state.isLoading) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {
                    items(state.listaEntradasHuacales) { entrada ->
                        EntradaHuacalCard(
                            entrada = entrada,
                            onClick = {
                                onEvent(ListEntradaHuacalUiEvent.Edit(entrada.entradaId))
                                editEntrada(entrada.entradaId)
                            },
                            onDelete = { onEvent(ListEntradaHuacalUiEvent.Delete(entrada.entradaId)) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun EntradaHuacalCard(
    entrada: EntradaHuacal,
    onClick: (EntradaHuacal) -> Unit,
    onDelete: (Int) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick(entrada) }
    ) {
        HorizontalDivider(
            Modifier,
            DividerDefaults.Thickness,
            color = MaterialTheme.colorScheme.outlineVariant
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = entrada.nombreCliente,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(4.dp))

                Row {
                    Text(
                        text = "Cant: ${entrada.cantidad}",
                        style = MaterialTheme.typography.bodySmall
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "Precio: $${entrada.precio}",
                        style = MaterialTheme.typography.bodySmall
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = entrada.fecha,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            IconButton(
                onClick = { onDelete(entrada.entradaId) },
                modifier = Modifier.size(40.dp)
            ) {
                Icon(
                    Icons.Outlined.Delete,
                    contentDescription = "Eliminar",
                    tint = MaterialTheme.colorScheme.error
                )
            }
        }

        Divider(color = MaterialTheme.colorScheme.outlineVariant)
    }
}
