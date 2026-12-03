package com.example.examen2parcial.model

import java.math.BigDecimal

data class ProductoConPrecios(
    val id: Int,
    val nombre: String,
    val precioUsd: BigDecimal,
    val precioEur: BigDecimal?,
    val precioBob: BigDecimal?
)

data class Cotizacion(val moneda: String, val tasaPorUsd: BigDecimal, val fecha: String)
data class Publicacion(val id: Int, val titulo: String, val contenido: String)
data class Boletin(val cotizaciones: List<Cotizacion>, val publicaciones: List<Publicacion>)
