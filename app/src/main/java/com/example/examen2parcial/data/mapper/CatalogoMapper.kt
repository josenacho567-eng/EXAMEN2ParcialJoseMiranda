package com.example.examen2parcial.data.mapper

import com.example.examen2parcial.data.remote.PaginaProductosDto
import com.example.examen2parcial.data.remote.TipoCambioDto
import com.example.examen2parcial.model.ProductoConPrecios
import java.math.RoundingMode

class CatalogoMapper {
    fun convertir(pagina: PaginaProductosDto, cambios: List<TipoCambioDto>): List<ProductoConPrecios> {
        val tasas = cambios.desdeUsd().associate { it.moneda to it.tasaPorUsd }
        return pagina.products.map { producto ->
            fun precioEn(moneda: String) = tasas[moneda]?.multiply(producto.price)
                ?.setScale(2, RoundingMode.HALF_UP)

            ProductoConPrecios(producto.id, producto.title, producto.price, precioEn("EUR"), precioEn("BOB"))
        }
    }
}
