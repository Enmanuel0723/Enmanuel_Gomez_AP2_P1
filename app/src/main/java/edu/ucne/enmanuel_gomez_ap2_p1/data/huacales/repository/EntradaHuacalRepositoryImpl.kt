package edu.ucne.enmanuel_gomez_ap2_p1.data.huacales.repository

import edu.ucne.enmanuel_gomez_ap2_p1.data.huacales.local.EntradaHuacalDao
import edu.ucne.enmanuel_gomez_ap2_p1.data.huacales.mapper.toDomain
import edu.ucne.enmanuel_gomez_ap2_p1.data.huacales.mapper.toEntity
import edu.ucne.enmanuel_gomez_ap2_p1.domain.huacales.model.EntradaHuacal
import edu.ucne.enmanuel_gomez_ap2_p1.domain.huacales.repository.EntradaHuacalRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class EntradaHuacalRepositoryImpl @Inject constructor(
    private val dao: EntradaHuacalDao,
) : EntradaHuacalRepository {
    override fun observeEntradasHuacales(): Flow<List<EntradaHuacal>> =
        dao.observeAll().map { list ->
            list.map {
                it.toDomain()
            }
        }

    override suspend fun delete(id: Int) =
        dao.deleteById(id)

    override fun observeByNombres(nombres: String): Flow<List<EntradaHuacal>> =
        dao.observeByNombres(nombres).map { list ->
            list.map {
                it.toDomain()
            }
        }

    override suspend fun existeNombreCliente(nombres: String, id: Int): Boolean =
        dao.nombreClienteExist(nombres, id)

    override suspend fun getEntradaHuacal(id: Int): EntradaHuacal? =
        dao.getById(id).toDomain()

    override suspend fun upsert(entrada: EntradaHuacal): Int {
        dao.save(entrada.toEntity())
        return entrada.entradaId
    }
}