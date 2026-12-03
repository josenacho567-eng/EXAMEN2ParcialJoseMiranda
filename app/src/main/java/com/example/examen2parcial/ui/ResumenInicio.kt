package com.example.examen2parcial.ui

data class ResumenInicio(
    val productos: String = "Cargando…",
    val boletin: String = "Cargando…",
    val favoritos: String = "Cargando…"
)

enum class SeccionProyecto(val ruta: String, val titulo: String, val descripcion: String) {
    CATALOGO("catalogo", "Catálogo", "Productos con precios en USD, EUR y BOB"),
    BOLETIN("boletin", "Boletín", "Cotizaciones por dólar y publicaciones"),
    FAVORITOS("favoritos", "Favoritos", "Productos guardados en este dispositivo")
}
