package edu.ucne.enmanuel_gomez_ap2_p1.ui.presentation.huacales.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.ucne.enmanuel_gomez_ap2_p1.domain.huacales.useCases.DeleteEntradaHuacalUseCase
import edu.ucne.enmanuel_gomez_ap2_p1.domain.huacales.useCases.GetEntradaHuacalUseCase
import edu.ucne.enmanuel_gomez_ap2_p1.domain.huacales.useCases.ObserveByNombreEntradaHuacalUseCase
import edu.ucne.enmanuel_gomez_ap2_p1.domain.huacales.useCases.ObserveEntradaHuacalUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ListEntradaHuacalViewModel @Inject constructor(
    private val observeEntradaHuacalUseCase: ObserveEntradaHuacalUseCase,
    private val observeByNombreEntradaHuacalUseCase: ObserveByNombreEntradaHuacalUseCase,
    private val deleteEntradaHuacalUseCase: DeleteEntradaHuacalUseCase,
    private val getEntradaHuacalUseCase: GetEntradaHuacalUseCase,
) : ViewModel() {
    private val _state = MutableStateFlow(ListEntradaHuacalUiState(isLoading = true))
    val state: StateFlow<ListEntradaHuacalUiState> = _state.asStateFlow()

    init {
        onEvent(ListEntradaHuacalUiEvent.Load)
    }

    fun onEvent(event: ListEntradaHuacalUiEvent) {
        when (event) {
            ListEntradaHuacalUiEvent.Load -> observe()
            ListEntradaHuacalUiEvent.CreateNew -> _state.update { it.copy(navigateToCreate = true) }
            is ListEntradaHuacalUiEvent.Delete -> onDelete(event.id)
            is ListEntradaHuacalUiEvent.Edit -> onEdit(event.id)
            is ListEntradaHuacalUiEvent.ShowMessage -> _state.update { it.copy(message = event.message) }
            is ListEntradaHuacalUiEvent.LoadByNombre -> observeByNombre(event.value)
        }
    }

    private fun observeByNombre(value: String) {
        viewModelScope.launch {
            observeByNombreEntradaHuacalUseCase(value).collectLatest { list ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        listaEntradasHuacales = list,
                        message = null
                    )
                }
            }
        }
    }

    private fun observe() {
        viewModelScope.launch {
            observeEntradaHuacalUseCase().collectLatest { list ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        listaEntradasHuacales = list,
                        message = null
                    )
                }
            }
        }
    }

    fun onNavigationHandled() {
        _state.update {
            it.copy(
                navigateToCreate = false,
                navigateToEditId = null
            )
        }
    }

    private fun onEdit(id: Int) {
        viewModelScope.launch {
            val entradaId = getEntradaHuacalUseCase(id)?.entradaId
            _state.update { it.copy(navigateToEditId = entradaId) }
        }
    }

    private fun onDelete(id: Int) {
        viewModelScope.launch {
            deleteEntradaHuacalUseCase(id)
            onEvent(ListEntradaHuacalUiEvent.ShowMessage("Eliminado!"))
        }
    }
}