package edu.ucne.enmanuel_gomez_ap2_p1.data.huacales.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface EntradaHuacalDao {
    @Query("""
        select * from entrada_huacales
        order by entradaId desc
    """)
    fun observeAll(): Flow<List<EntradaHuacalEntity>>

    @Query("""
        select * from entrada_huacales
        where entradaId = :id
    """)
    suspend fun getById(id: Int): EntradaHuacalEntity

    @Delete
    suspend fun delete(jugador: EntradaHuacalEntity)

    @Upsert
    suspend fun save(entrada: EntradaHuacalEntity)

    @Query("""
        delete from entrada_huacales
        where entradaId = :id
        """)
    suspend fun deleteById(id: Int)

    @Query("""
        select * from entrada_huacales 
        where nombreCliente = :nombres
    """)
    fun observeByNombres(nombres: String): Flow<List<EntradaHuacalEntity>>

    @Query("""
        select exists(
            select 1 from entrada_huacales 
            where nombreCliente = :nombres
            and entradaId != :id
        )
    """)
    suspend fun nombreClienteExist(nombres: String, id: Int): Boolean

}