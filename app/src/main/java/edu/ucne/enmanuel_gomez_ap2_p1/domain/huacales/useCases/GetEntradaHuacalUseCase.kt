package edu.ucne.enmanuel_gomez_ap2_p1.domain.huacales.useCases

import edu.ucne.enmanuel_gomez_ap2_p1.domain.huacales.repository.EntradaHuacalRepository
import javax.inject.Inject

class GetEntradaHuacalUseCase @Inject constructor(
    private val repository: EntradaHuacalRepository
) {
    suspend operator fun invoke(id: Int) = repository.getEntradaHuacal(id)
}