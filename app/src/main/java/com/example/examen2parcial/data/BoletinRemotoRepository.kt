package com.example.examen2parcial.data

import com.example.examen2parcial.data.mapper.BoletinMapper
import com.example.examen2parcial.data.remote.FrankfurterApiService
import com.example.examen2parcial.data.remote.JsonPlaceholderApiService
import com.example.examen2parcial.model.BoletinRepository
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope

class BoletinRemotoRepository(
    private val cambios: FrankfurterApiService,
    private val publicaciones: JsonPlaceholderApiService,
    private val mapper: BoletinMapper
) : BoletinRepository {
    override suspend fun obtenerBoletin() = consultaRemota {
        coroutineScope {
            val articulos = async { publicaciones.publicaciones() }
            val tasas = cambios.cotizaciones()
            mapper.convertir(tasas, articulos.await())
        }
    }
}
