package com.example.examen2parcial.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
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
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = "inicio") {
        composable("inicio") {
            val resumen by viewModel.resumenInicio.collectAsState()
            InicioScreen(resumen) { seccion -> nav.navigate(seccion.ruta) }
        }
        listOf(SeccionProyecto.CATALOGO, SeccionProyecto.BOLETIN).forEach { seccion ->
            composable(seccion.ruta) {
                ConsultasTabs(viewModel, seccion == SeccionProyecto.BOLETIN) {
                    nav.navigate(SeccionProyecto.FAVORITOS.ruta)
                }
            }
        }
        composable(SeccionProyecto.FAVORITOS.ruta) {
            val favoritos by viewModel.favoritos.collectAsState()
            Scaffold { margen ->
                Column(Modifier.fillMaxSize().padding(margen)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        TextButton(onClick = { nav.popBackStack() }) { Text("Volver") }
                        Text("Favoritos", style = MaterialTheme.typography.titleLarge)
                    }
                    val productos = favoritos
                    when {
                        productos == null -> CircularProgressIndicator(Modifier.align(Alignment.CenterHorizontally))
                        productos.isEmpty() -> Text("Aún no tienes favoritos", Modifier.padding(16.dp))
                        else -> CatalogoLista(productos, { true }, viewModel::marcarFavorito)
                    }
                }
            }
        }
    }
}

@Composable
private fun ConsultasTabs(viewModel: ConsultasViewModel, iniciarEnBoletin: Boolean, verFavoritos: () -> Unit) {
    var verBoletin by rememberSaveable { mutableStateOf(iniciarEnBoletin) }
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
                TextButton(onClick = verFavoritos, modifier = Modifier.align(Alignment.End)) {
                    Icon(Icons.Filled.Favorite, contentDescription = null)
                    Text("Ver favoritos")
                }
                Contenido(estado.resultado, viewModel::cargarCatalogo) { productos ->
                    CatalogoLista(productos, { it in estado.favoritosIds }, viewModel::marcarFavorito)
                }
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
private fun CatalogoLista(
    productos: List<ProductoConPrecios>,
    esFavorito: (Int) -> Boolean,
    marcar: (ProductoConPrecios, Boolean) -> Unit
) {
    var seleccionado by rememberSaveable { mutableStateOf<Int?>(null) }
    val detalle = productos.firstOrNull { it.id == seleccionado }
    if (detalle != null) {
        AlertDialog(
            onDismissRequest = { seleccionado = null },
            title = { Text(detalle.nombre) },
            text = { Precios(detalle) },
            dismissButton = { Corazon(esFavorito(detalle.id)) { marcar(detalle, it) } },
            confirmButton = { TextButton(onClick = { seleccionado = null }) { Text("Cerrar") } }
        )
    }
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        if (productos.isEmpty()) item { Text("Sin productos") }
        items(productos, key = { it.id }) { producto ->
            OutlinedCard(onClick = { seleccionado = producto.id }, modifier = Modifier.fillMaxWidth()) {
                Row(Modifier.padding(16.dp)) {
                    Column(Modifier.weight(1f)) {
                        Text(producto.nombre, style = MaterialTheme.typography.titleMedium)
                        Precios(producto)
                    }
                    Corazon(esFavorito(producto.id)) { marcar(producto, it) }
                }
            }
        }
    }
}

@Composable
private fun Corazon(activo: Boolean, marcar: (Boolean) -> Unit) {
    IconToggleButton(checked = activo, onCheckedChange = marcar) {
        Icon(
            imageVector = if (activo) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
            contentDescription = if (activo) "Quitar de favoritos" else "Agregar a favoritos",
            tint = if (activo) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun Precios(producto: ProductoConPrecios) {
    Column {
        Text("USD ${producto.precioUsd.toPlainString()}")
        Text("EUR ${producto.precioEur?.toPlainString() ?: "sin cotización"}")
        Text("BOB ${producto.precioBob?.toPlainString() ?: "sin cotización"}")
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
