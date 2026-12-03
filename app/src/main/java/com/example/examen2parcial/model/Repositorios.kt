package com.example.examen2parcial.model

sealed interface Resultado<out T> {
    data class Exito<T>(val datos: T) : Resultado<T>
    data class Error(val mensaje: String) : Resultado<Nothing>
}

interface CatalogoRepository {
    suspend fun obtenerCatalogo(): Resultado<List<ProductoConPrecios>>
}

interface BoletinRepository {
    suspend fun obtenerBoletin(): Resultado<Boletin>
}
