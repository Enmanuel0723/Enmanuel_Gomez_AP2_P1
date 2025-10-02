package edu.ucne.enmanuel_gomez_ap2_p1.data.huacales.mapper

import edu.ucne.enmanuel_gomez_ap2_p1.data.huacales.local.EntradaHuacalEntity
import edu.ucne.enmanuel_gomez_ap2_p1.domain.huacales.model.EntradaHuacal

fun EntradaHuacalEntity.toDomain(): EntradaHuacal = EntradaHuacal(
    entradaId = entradaId,
    nombreCliente = nombreCliente,
    cantidad = cantidad,
    precio = precio,
    fecha = fecha
)

fun EntradaHuacal.toEntity(): EntradaHuacalEntity = EntradaHuacalEntity(
    entradaId = entradaId,
    nombreCliente = nombreCliente,
    cantidad = cantidad,
    precio = precio,
    fecha = fecha
)