package com.example.examen2parcial.data.mapper

import com.example.examen2parcial.data.local.FavoritoEntity
import com.example.examen2parcial.model.ProductoConPrecios

fun ProductoConPrecios.aEntidad() = FavoritoEntity(
    id, nombre, precioUsd.toPlainString(), precioEur?.toPlainString(), precioBob?.toPlainString()
)

fun FavoritoEntity.aProducto() = ProductoConPrecios(
    id, nombre, precioUsd.toBigDecimal(), precioEur?.toBigDecimal(), precioBob?.toBigDecimal()
)
