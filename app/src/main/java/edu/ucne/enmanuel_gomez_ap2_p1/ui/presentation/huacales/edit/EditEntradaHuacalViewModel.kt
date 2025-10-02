package edu.ucne.enmanuel_gomez_ap2_p1.ui.presentation.huacales.edit

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.ucne.enmanuel_gomez_ap2_p1.domain.huacales.useCases.DeleteEntradaHuacalUseCase
import edu.ucne.enmanuel_gomez_ap2_p1.domain.huacales.useCases.GetEntradaHuacalUseCase
import edu.ucne.enmanuel_gomez_ap2_p1.domain.huacales.useCases.UpsertEntradaHuacalUseCase
import edu.ucne.enmanuel_gomez_ap2_p1.domain.huacales.useCases.ValidateNombreClienteExistsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import androidx.lifecycle.viewModelScope
import edu.ucne.enmanuel_gomez_ap2_p1.domain.huacales.model.EntradaHuacal
import edu.ucne.enmanuel_gomez_ap2_p1.domain.huacales.useCases.validateCantidad
import edu.ucne.enmanuel_gomez_ap2_p1.domain.huacales.useCases.validateFecha
import edu.ucne.enmanuel_gomez_ap2_p1.domain.huacales.useCases.validateNombreCliente
import edu.ucne.enmanuel_gomez_ap2_p1.domain.huacales.useCases.validatePrecio
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EditEntradaHuacalViewModel @Inject constructor(
    private val getEntradaHuacalUseCase: GetEntradaHuacalUseCase,
    private val upsertEntradaHuacalUseCase: UpsertEntradaHuacalUseCase,
    private val deleteEntradaHuacalUseCase: DeleteEntradaHuacalUseCase,
    private val validateNombreClienteExistsUseCase: ValidateNombreClienteExistsUseCase,
) : ViewModel() {
    private val _state = MutableStateFlow(EditEntradaHuacalUiState())
    val state: StateFlow<EditEntradaHuacalUiState> = _state.asStateFlow()

    fun onEvent(event: EditEntradaHuacalUiEvent) {
        when (event) {
            is EditEntradaHuacalUiEvent.Load -> onLoad(event.id)
            is EditEntradaHuacalUiEvent.CantidadChange -> onCantidadChange(event.value)
            is EditEntradaHuacalUiEvent.FechaChange -> onFechaChange(event.value)
            is EditEntradaHuacalUiEvent.NombreClienteChange -> onNombreCliente(event.value)
            is EditEntradaHuacalUiEvent.PrecioChange -> onPrecioChange(event.value)

            EditEntradaHuacalUiEvent.Save -> onSave()
            EditEntradaHuacalUiEvent.Delete -> onDelete()
        }
    }

    private fun onDelete() {
        val id = state.value.entradaId ?: return
        viewModelScope.launch {
            _state.update { it.copy(isDeleting = true) }
            deleteEntradaHuacalUseCase(id)
            _state.update {
                it.copy(
                    isDeleting = false,
                    deleted = true
                )
            }
        }
    }

    private fun onSave() {
        viewModelScope.launch {
            val id = state.value.entradaId ?: 0
            val nombreCliente = state.value.nombreCliente
            val precio = state.value.precio
            val fecha = state.value.fecha
            val cantidad = state.value.cantidad

            val nombresDuplicadosValidation = validateNombreClienteExistsUseCase(
                nombres = nombreCliente,
                idExcluido = id
            )
            val nombresValidation = validateNombreCliente(nombreCliente)
            val cantidadValidation = validateCantidad(cantidad)
            val precioValidation = validatePrecio(precio)
            val fechaValidation = validateFecha(fecha)

            if (!nombresValidation.isValid ||
                !cantidadValidation.isValid ||
                !nombresDuplicadosValidation.isValid ||
                !precioValidation.isValid ||
                !fechaValidation.isValid
            ){
                _state.update {
                    it.copy(
                        errorNombreCliente = nombresValidation.error,
                        errorCantidad = cantidadValidation.error,
                        errorNombreClienteVacio = nombresDuplicadosValidation.error,
                        errorFecha = fechaValidation.error,
                        errorPrecio = precioValidation.error
                    )
                }
                return@launch
            }
            _state.update { it.copy(isSaving = true) }
            val entradaHuacal = EntradaHuacal(
                entradaId = id,
                nombreCliente = nombreCliente,
                cantidad = cantidad.toInt(),
                precio = precio.toDouble(),
                fecha = fecha
            )
            val result = upsertEntradaHuacalUseCase(entradaHuacal)
            result.onSuccess { newId ->
                _state.update {
                    it.copy(
                        isSaving = false,
                        saved = true,
                        entradaId = newId
                    )
                }
            }.onFailure { e ->
                _state.update { it.copy(isSaving = false) }
            }
        }
    }

    private fun onPrecioChange(value: String) {
        viewModelScope.launch {
            _state.update {
                it.copy(
                    precio = value,
                    errorPrecio = ""
                )
            }
        }
    }

    private fun onFechaChange(value: String) {
        viewModelScope.launch {
            _state.update {
                it.copy(
                    fecha = value,
                    errorFecha = ""
                )
            }
        }
    }

    private fun onNombreCliente(value: String) {
        viewModelScope.launch {
            _state.update {
                it.copy(
                    nombreCliente = value,
                    errorNombreCliente = ""
                )
            }
        }
    }

    private fun onCantidadChange(value: String) {
        viewModelScope.launch {
            _state.update {
                it.copy(
                    cantidad = value,
                    errorCantidad = ""
                )
            }
        }
    }

    private fun onLoad(id: Int) {
        if (id == 0) {
            _state.update {
                it.copy(
                    isNew = true,
                    entradaId = null
                )
            }
            return
        }
        viewModelScope.launch {
            val entrada = getEntradaHuacalUseCase(id)
            if (entrada != null) {
                _state.update {
                    it.copy(
                        isNew = false,
                        entradaId = entrada.entradaId,
                        nombreCliente = entrada.nombreCliente,
                        cantidad = entrada.cantidad.toString(),
                        precio = entrada.precio.toString(),
                        fecha = entrada.fecha,
                    )
                }
            }
        }
    }
}