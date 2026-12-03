package com.example.examen2parcial.model

import kotlinx.coroutines.flow.Flow

sealed interface Resultado<out T> {
    data class Exito<T>(val datos: T) : Resultado<T>
    data class Error(val mensaje: String) : Resultado<Nothing>
}

interface CatalogoRepository {
    fun observarFavoritos(): Flow<List<ProductoConPrecios>>
    fun observarIdsFavoritos(): Flow<Set<Int>>
    suspend fun guardarFavorito(producto: ProductoConPrecios)
    suspend fun quitarFavorito(id: Int)

    suspend fun obtenerCatalogo(): Resultado<List<ProductoConPrecios>>
}

interface BoletinRepository {
    suspend fun obtenerBoletin(): Resultado<Boletin>
}
