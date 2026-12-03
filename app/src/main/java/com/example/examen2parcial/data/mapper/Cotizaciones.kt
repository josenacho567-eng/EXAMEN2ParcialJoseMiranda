package com.example.examen2parcial.data.mapper

import com.example.examen2parcial.data.remote.TipoCambioDto
import com.example.examen2parcial.model.Cotizacion

internal fun List<TipoCambioDto>.desdeUsd(): List<Cotizacion> =
    filter { it.base.equals("USD", ignoreCase = true) }
        .map { Cotizacion(it.quote.uppercase(), it.rate, it.date) }
