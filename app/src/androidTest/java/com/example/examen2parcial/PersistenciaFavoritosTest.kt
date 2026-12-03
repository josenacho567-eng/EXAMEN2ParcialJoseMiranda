package com.example.examen2parcial

import android.content.Context
import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.example.examen2parcial.data.local.CatalogoDatabase
import com.example.examen2parcial.data.mapper.aEntidad
import com.example.examen2parcial.data.mapper.aProducto
import com.example.examen2parcial.model.ProductoConPrecios
import java.util.UUID
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class PersistenciaFavoritosTest {
    @Test
    fun favoritosPersistenAlReabrirLaBaseYSePuedenQuitar() = runBlocking {
        val contexto: Context = InstrumentationRegistry.getInstrumentation().targetContext
        val archivo = "prueba-favoritos-${UUID.randomUUID()}.db"
        fun abrir() = Room.databaseBuilder(contexto, CatalogoDatabase::class.java, archivo).build()
        val producto = ProductoConPrecios(1, "Cuaderno", "3.50".toBigDecimal(), null, "24.10".toBigDecimal())
        try {
            val inicial = abrir()
            try {
                inicial.favoritoDao().guardar(producto.aEntidad())
            } finally {
                inicial.close()
            }
            val db = abrir()
            try {
                val dao = db.favoritoDao()
                assertEquals(listOf(producto.id), dao.observarIds().first())
                assertEquals(producto, dao.observarFavoritos().first().single().aProducto())
                dao.quitar(producto.id)
                assertTrue(dao.observarFavoritos().first().isEmpty())
            } finally {
                db.close()
            }
        } finally {
            contexto.deleteDatabase(archivo)
        }
    }
}
