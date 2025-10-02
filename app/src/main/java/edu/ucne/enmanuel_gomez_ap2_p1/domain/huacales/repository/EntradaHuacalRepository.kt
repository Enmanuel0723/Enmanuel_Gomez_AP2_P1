package edu.ucne.enmanuel_gomez_ap2_p1.domain.huacales.repository

import edu.ucne.enmanuel_gomez_ap2_p1.domain.huacales.model.EntradaHuacal
import kotlinx.coroutines.flow.Flow

interface EntradaHuacalRepository {
    fun observeEntradasHuacales(): Flow<List<EntradaHuacal>>
    suspend fun getEntradaHuacal(id: Int): EntradaHuacal?
    suspend fun upsert(entrada: EntradaHuacal): Int
    suspend fun delete(id: Int)
    fun observeByNombres(nombres: String): Flow<List<EntradaHuacal>>
    suspend fun existeNombreCliente(nombres: String, id: Int): Boolean
}