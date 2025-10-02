package edu.ucne.enmanuel_gomez_ap2_p1.domain.huacales.useCases

import edu.ucne.enmanuel_gomez_ap2_p1.domain.huacales.model.EntradaHuacal
import edu.ucne.enmanuel_gomez_ap2_p1.domain.huacales.repository.EntradaHuacalRepository
import javax.inject.Inject

class UpsertEntradaHuacalUseCase @Inject constructor(
    private val repository: EntradaHuacalRepository
) {
    suspend operator fun invoke(entrada: EntradaHuacal): Result<Int> {
        val nombresResult = validateNombreCliente(entrada.nombreCliente)
        if(!nombresResult.isValid)
            return Result.failure(IllegalArgumentException(nombresResult.error))

        val cantidadResult = validateCantidad(entrada.cantidad.toString())
        if(!cantidadResult.isValid)
            return Result.failure(IllegalArgumentException(cantidadResult.error))

        val precioResult = validatePrecio(entrada.precio.toString())
        if(!precioResult.isValid)
            return Result.failure(IllegalArgumentException(precioResult.error))

        val fechaResult = validatePrecio(entrada.fecha)
        if(!fechaResult.isValid)
            return Result.failure(IllegalArgumentException(fechaResult.error))

        return runCatching { repository.upsert(entrada) }
    }
}