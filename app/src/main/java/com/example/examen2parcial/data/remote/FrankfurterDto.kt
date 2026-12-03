package com.example.examen2parcial.data.remote

import java.math.BigDecimal

data class TipoCambioDto(val date: String, val base: String, val quote: String, val rate: BigDecimal)
