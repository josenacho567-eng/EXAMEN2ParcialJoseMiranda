package com.example.examen2parcial.data.remote

import java.math.BigDecimal

data class PaginaProductosDto(val products: List<ProductoDto>)

data class ProductoDto(val id: Int, val title: String, val price: BigDecimal)
