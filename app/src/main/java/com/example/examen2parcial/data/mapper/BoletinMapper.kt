package com.example.examen2parcial.data.mapper

import com.example.examen2parcial.data.remote.PublicacionDto
import com.example.examen2parcial.data.remote.TipoCambioDto
import com.example.examen2parcial.model.Boletin
import com.example.examen2parcial.model.Publicacion

class BoletinMapper {
    fun convertir(cambios: List<TipoCambioDto>, publicaciones: List<PublicacionDto>) = Boletin(
        cotizaciones = cambios.desdeUsd(),
        publicaciones = publicaciones.map { Publicacion(it.id, it.title, it.body) }
    )
}
