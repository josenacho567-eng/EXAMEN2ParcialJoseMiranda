package com.example.examen2parcial.data

import com.example.examen2parcial.data.mapper.CatalogoMapper
import com.example.examen2parcial.data.remote.FrankfurterApiService
import com.example.examen2parcial.data.remote.DummyJsonApiService
import com.example.examen2parcial.model.CatalogoRepository
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope

class CatalogoRemotoRepository(
    private val productos: DummyJsonApiService,
    private val cambios: FrankfurterApiService,
    private val mapper: CatalogoMapper
) : CatalogoRepository {
    override suspend fun obtenerCatalogo() = consultaRemota {
        coroutineScope {
            val pagina = async { productos.productos() }
            val tasas = cambios.cotizaciones()
            mapper.convertir(pagina.await(), tasas)
        }
    }
}
