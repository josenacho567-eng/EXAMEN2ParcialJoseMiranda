package com.example.examen2parcial.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.examen2parcial.model.Boletin
import com.example.examen2parcial.model.ProductoConPrecios
import com.example.examen2parcial.model.Resultado

@Composable
fun ConsultasScreen(viewModel: ConsultasViewModel) {
    var verBoletin by rememberSaveable { mutableStateOf(false) }
    Scaffold { margen ->
        Column(Modifier.fillMaxSize().padding(margen)) {
            SecondaryTabRow(selectedTabIndex = if (verBoletin) 1 else 0) {
                Tab(selected = !verBoletin, onClick = { verBoletin = false }, text = { Text("Catálogo") })
                Tab(selected = verBoletin, onClick = { verBoletin = true }, text = { Text("Boletín") })
            }
            if (verBoletin) {
                val estado by viewModel.boletin.collectAsState()
                Contenido(estado, viewModel::cargarBoletin) { BoletinLista(it) }
            } else {
                val estado by viewModel.catalogo.collectAsState()
                Contenido(estado, viewModel::cargarCatalogo) { CatalogoLista(it) }
            }
        }
    }
}

@Composable
private fun <T> Contenido(
    estado: Resultado<T>?,
    reintentar: () -> Unit,
    mostrar: @Composable (T) -> Unit
) {
    when (estado) {
        null -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
        is Resultado.Error -> Column(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(estado.mensaje)
            Button(onClick = reintentar) { Text("Reintentar") }
        }
        is Resultado.Exito -> mostrar(estado.datos)
    }
}

@Composable
private fun CatalogoLista(productos: List<ProductoConPrecios>) {
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        if (productos.isEmpty()) item { Text("Sin productos") }
        items(productos, key = { it.id }) { producto ->
            OutlinedCard(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text(producto.nombre, style = MaterialTheme.typography.titleMedium)
                    Text("USD ${producto.precioUsd.toPlainString()}")
                    Text("EUR ${producto.precioEur?.toPlainString() ?: "sin cotización"}")
                    Text("BOB ${producto.precioBob?.toPlainString() ?: "sin cotización"}")
                }
            }
        }
    }
}

@Composable
private fun BoletinLista(boletin: Boletin) {
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { Text("Cotizaciones por dólar", style = MaterialTheme.typography.titleLarge) }
        if (boletin.cotizaciones.isEmpty()) item { Text("Sin cotizaciones") }
        items(boletin.cotizaciones) { cambio ->
            Text("1 USD = ${cambio.tasaPorUsd.toPlainString()} ${cambio.moneda} · ${cambio.fecha}")
        }
        item { Text("Publicaciones", style = MaterialTheme.typography.titleLarge) }
        if (boletin.publicaciones.isEmpty()) item { Text("Sin publicaciones") }
        items(boletin.publicaciones, key = { it.id }) { publicacion ->
            Column {
                Text(publicacion.titulo, style = MaterialTheme.typography.titleMedium)
                Text(publicacion.contenido)
            }
        }
    }
}
