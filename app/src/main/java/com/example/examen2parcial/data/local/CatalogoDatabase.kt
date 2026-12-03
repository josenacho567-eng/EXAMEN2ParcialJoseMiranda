package com.example.examen2parcial.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [FavoritoEntity::class], version = 1, exportSchema = false)
abstract class CatalogoDatabase : RoomDatabase() {
    abstract fun favoritoDao(): FavoritoDao

    companion object {
        @Volatile private var instancia: CatalogoDatabase? = null

        fun obtener(context: Context): CatalogoDatabase = instancia ?: synchronized(this) {
            instancia ?: Room.databaseBuilder(
                context.applicationContext, CatalogoDatabase::class.java, "catalogo.db"
            ).build().also { instancia = it }
        }
    }
}
