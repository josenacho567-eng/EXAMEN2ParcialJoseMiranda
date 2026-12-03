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
import kotlinx.coroutines.launch

class ConsultasViewModel(
    private val catalogoRepository: CatalogoRepository,
    private val boletinRepository: BoletinRepository
) : ViewModel() {
    private val _catalogo = MutableStateFlow<Resultado<List<ProductoConPrecios>>?>(null)
    val catalogo = _catalogo.asStateFlow()

    private val _boletin = MutableStateFlow<Resultado<Boletin>?>(null)
    val boletin = _boletin.asStateFlow()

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
