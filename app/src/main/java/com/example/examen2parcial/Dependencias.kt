package com.example.examen2parcial

import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import com.example.examen2parcial.data.local.CatalogoDatabase
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.examen2parcial.data.BoletinRemotoRepository
import com.example.examen2parcial.data.CatalogoRemotoRepository
import com.example.examen2parcial.data.mapper.BoletinMapper
import com.example.examen2parcial.data.mapper.CatalogoMapper
import com.example.examen2parcial.data.remote.RetrofitClient
import com.example.examen2parcial.ui.ConsultasViewModel

object Dependencias {
    val factory = viewModelFactory {
        initializer {
            val dao = CatalogoDatabase.obtener(checkNotNull(this[APPLICATION_KEY])).favoritoDao()
            ConsultasViewModel(
                CatalogoRemotoRepository(RetrofitClient.productos, RetrofitClient.cambios, CatalogoMapper(), dao),
                BoletinRemotoRepository(RetrofitClient.cambios, RetrofitClient.publicaciones, BoletinMapper())
            )
        }
    }
}
