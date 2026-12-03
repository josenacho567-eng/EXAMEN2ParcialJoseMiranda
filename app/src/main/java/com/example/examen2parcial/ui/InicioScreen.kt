package com.example.examen2parcial.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun InicioScreen(resumen: ResumenInicio, abrir: (SeccionProyecto) -> Unit) {
    Scaffold { margen ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(margen),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item { Text("Inicio", style = MaterialTheme.typography.headlineLarge) }
            SeccionProyecto.entries.forEach { seccion ->
                item(key = seccion.ruta) {
                    OutlinedCard(onClick = { abrir(seccion) }, modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(seccion.titulo, style = MaterialTheme.typography.titleLarge)
                            Text(seccion.descripcion)
                            val estado = when (seccion) {
                                SeccionProyecto.CATALOGO -> resumen.productos
                                SeccionProyecto.BOLETIN -> resumen.boletin
                                SeccionProyecto.FAVORITOS -> resumen.favoritos
                            }
                            Text(estado, style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary)
                        }
                    }
                }
            }
        }
    }
}
