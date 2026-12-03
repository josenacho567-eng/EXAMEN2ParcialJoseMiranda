package com.example.examen2parcial.data.local
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favoritos")
data class FavoritoEntity(
    @PrimaryKey val id: Int,
    val nombre: String,
    val precioUsd: String,
    val precioEur: String?,
    val precioBob: String?,
    val agregadoEn: Long = System.currentTimeMillis()
)
