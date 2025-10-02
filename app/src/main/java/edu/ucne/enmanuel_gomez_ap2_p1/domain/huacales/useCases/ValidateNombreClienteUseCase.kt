package edu.ucne.enmanuel_gomez_ap2_p1.domain.huacales.useCases

import edu.ucne.enmanuel_gomez_ap2_p1.domain.huacales.repository.EntradaHuacalRepository
import javax.inject.Inject

class ValidateNombreClienteExistsUseCase @Inject constructor(
    private val repository: EntradaHuacalRepository
) {
    suspend operator fun invoke(nombres: String, idExcluido: Int): ValidationResult {
        val existe = repository.existeNombreCliente(
            nombres = nombres.trim().lowercase(),
            id = idExcluido,
        )
        return if (existe) {
            ValidationResult(
                isValid = false,
                error = "Ya existe una entrada con ese nombre de cliente"
            )
        } else {
            ValidationResult(true)
        }
    }
}