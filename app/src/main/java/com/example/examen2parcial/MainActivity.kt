package com.example.examen2parcial

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.examen2parcial.ui.ConsultasScreen
import com.example.examen2parcial.ui.theme.Examen2ParcialTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Examen2ParcialTheme {
                ConsultasScreen(viewModel(factory = Dependencias.factory))
            }
        }
    }
}
