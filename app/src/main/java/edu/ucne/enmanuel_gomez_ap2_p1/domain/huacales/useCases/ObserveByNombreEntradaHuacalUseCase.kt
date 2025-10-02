package edu.ucne.enmanuel_gomez_ap2_p1.domain.huacales.useCases

import edu.ucne.enmanuel_gomez_ap2_p1.domain.huacales.model.EntradaHuacal
import edu.ucne.enmanuel_gomez_ap2_p1.domain.huacales.repository.EntradaHuacalRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveByNombreEntradaHuacalUseCase @Inject constructor(
    private val repository: EntradaHuacalRepository
) {
    operator fun invoke(nombres: String): Flow<List<EntradaHuacal>> =
        repository.observeByNombres(nombres)
}