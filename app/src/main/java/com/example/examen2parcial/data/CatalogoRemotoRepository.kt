package com.example.examen2parcial.data

import com.example.examen2parcial.data.mapper.CatalogoMapper
import com.example.examen2parcial.data.remote.FrankfurterApiService
import com.example.examen2parcial.data.remote.DummyJsonApiService
import com.example.examen2parcial.model.CatalogoRepository
import com.example.examen2parcial.data.local.FavoritoDao
import com.example.examen2parcial.data.mapper.aEntidad
import com.example.examen2parcial.data.mapper.aProducto
import com.example.examen2parcial.model.ProductoConPrecios
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope

class CatalogoRemotoRepository(
    private val productos: DummyJsonApiService,
    private val cambios: FrankfurterApiService,
    private val mapper: CatalogoMapper,
    private val favoritos: FavoritoDao
) : CatalogoRepository {
    override suspend fun obtenerCatalogo() = consultaRemota {
        coroutineScope {
            val pagina = async { productos.productos() }
            val tasas = cambios.cotizaciones()
            mapper.convertir(pagina.await(), tasas)
        }
    }

    override fun observarFavoritos() = favoritos.observarFavoritos().map { filas ->
        filas.map { it.aProducto() }
    }

    override fun observarIdsFavoritos() = favoritos.observarIds().map { it.toSet() }

    override suspend fun guardarFavorito(producto: ProductoConPrecios) = favoritos.guardar(producto.aEntidad())

    override suspend fun quitarFavorito(id: Int) = favoritos.quitar(id)
}
