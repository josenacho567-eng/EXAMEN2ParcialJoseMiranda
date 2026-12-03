package com.example.examen2parcial.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.examen2parcial.model.Boletin
import com.example.examen2parcial.model.BoletinRepository
import com.example.examen2parcial.model.CatalogoRepository
import com.example.examen2parcial.model.ProductoConPrecios
import com.example.examen2parcial.model.Resultado
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class CatalogoUiState(
    val resultado: Resultado<List<ProductoConPrecios>>? = null,
    val favoritosIds: Set<Int> = emptySet()
)

class ConsultasViewModel(
    private val catalogoRepository: CatalogoRepository,
    private val boletinRepository: BoletinRepository
) : ViewModel() {
    private val _catalogo = MutableStateFlow<Resultado<List<ProductoConPrecios>>?>(null)
    val catalogo = combine(_catalogo, catalogoRepository.observarIdsFavoritos()) { resultado, ids ->
        CatalogoUiState(resultado, ids)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), CatalogoUiState())

    val favoritos = catalogoRepository.observarFavoritos()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    fun marcarFavorito(producto: ProductoConPrecios, marcar: Boolean) {
        viewModelScope.launch {
            if (marcar) catalogoRepository.guardarFavorito(producto)
            else catalogoRepository.quitarFavorito(producto.id)
        }
    }

    private val _boletin = MutableStateFlow<Resultado<Boletin>?>(null)
    val boletin = _boletin.asStateFlow()

    val resumenInicio = combine(catalogo, boletin, favoritos) { catalogo, boletin, favoritos ->
        ResumenInicio(
            productos = catalogo.resultado.resumen { "${it.size} productos" },
            boletin = boletin.resumen { "${it.publicaciones.size} publicaciones · ${it.cotizaciones.size} cotizaciones" },
            favoritos = favoritos?.let { "${it.size} guardados" } ?: "Cargando…"
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ResumenInicio())

    init {
        cargarCatalogo()
        cargarBoletin()
    }

    fun cargarCatalogo() {
        _catalogo.value = null
        viewModelScope.launch { _catalogo.value = catalogoRepository.obtenerCatalogo() }
    }

    fun cargarBoletin() {
        _boletin.value = null
        viewModelScope.launch { _boletin.value = boletinRepository.obtenerBoletin() }
    }
}


private fun <T> Resultado<T>?.resumen(describir: (T) -> String): String = when (this) {
    null -> "Cargando…"
    is Resultado.Error -> "Error de consulta"
    is Resultado.Exito -> describir(datos)
}
