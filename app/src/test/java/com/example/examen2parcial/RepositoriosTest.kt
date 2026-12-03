package com.example.examen2parcial

import com.example.examen2parcial.data.BoletinRemotoRepository
import com.example.examen2parcial.data.CatalogoRemotoRepository
import com.example.examen2parcial.data.mapper.BoletinMapper
import com.example.examen2parcial.data.mapper.CatalogoMapper
import com.example.examen2parcial.data.remote.*
import com.example.examen2parcial.model.*
import com.example.examen2parcial.data.local.FavoritoDao
import com.example.examen2parcial.data.local.FavoritoEntity
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test

class RepositoriosTest {
    private val cambios = object : FrankfurterApiService {
        override suspend fun cotizaciones() = listOf(
            TipoCambioDto("2026-01-02", "USD", "EUR", "0.905".toBigDecimal())
        )
    }

    @Test
    fun catalogoConvierteConRedondeoYConservaMonedaAusente() = runBlocking {
        val productos = object : DummyJsonApiService {
            override suspend fun productos() = PaginaProductosDto(
                listOf(ProductoDto(1, "Cuaderno", "3.00".toBigDecimal()))
            )
        }
        val dao = object : FavoritoDao {
            override fun observarFavoritos(): Nothing = error("La consulta remota accedió a Room")
            override fun observarIds(): Nothing = error("La consulta remota accedió a Room")
            override suspend fun guardar(favorito: FavoritoEntity): Nothing = error("Escritura inesperada")
            override suspend fun quitar(id: Int): Nothing = error("Borrado inesperado")
        }
        val repo = CatalogoRemotoRepository(productos, cambios, CatalogoMapper(), dao)
        val esperado = ProductoConPrecios(1, "Cuaderno", "3.00".toBigDecimal(), "2.72".toBigDecimal(), null)
        assertEquals(Resultado.Exito(listOf(esperado)), repo.obtenerCatalogo())
    }

    @Test
    fun boletinConservaFechaDeCotizacionYPublicacion() = runBlocking {
        val publicaciones = object : JsonPlaceholderApiService {
            override suspend fun publicaciones() = listOf(PublicacionDto(17, "Título", "Texto"))
        }
        val repo = BoletinRemotoRepository(cambios, publicaciones, BoletinMapper())
        val esperado = Boletin(
            listOf(Cotizacion("EUR", "0.905".toBigDecimal(), "2026-01-02")),
            listOf(Publicacion(17, "Título", "Texto"))
        )
        assertEquals(Resultado.Exito(esperado), repo.obtenerBoletin())
    }
}
