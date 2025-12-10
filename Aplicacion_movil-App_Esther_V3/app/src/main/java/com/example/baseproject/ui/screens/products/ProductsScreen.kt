package com.example.baseproject.ui.screens.products

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.baseproject.model.Producto
import com.example.baseproject.ui.viewmodel.ProductViewModel
import com.example.baseproject.R
import com.example.baseproject.ui.theme.petSafe

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductsScreen(
    onProductClick: (Producto) -> Unit,
    onBackClick: () -> Unit,
    viewModel: ProductViewModel = viewModel()
) {
    val listaProductos by viewModel.productos.collectAsState()
    var textoBusqueda by remember { mutableStateOf("") }
    val colorFondo = Color(0xFFF0F4F8)

    val productosFiltrados = remember(textoBusqueda, listaProductos) {
        if (textoBusqueda.isBlank()) {
            listaProductos
        } else {
            listaProductos.filter {
                it.nombre.contains(textoBusqueda, ignoreCase = true) ||
                        it.descripcion.contains(textoBusqueda, ignoreCase = true)
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Productos", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = petSafe)
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(colorFondo)
                .padding(paddingValues)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "Encuentra el mejor precio",
                    style = MaterialTheme.typography.headlineSmall
                )
                OutlinedTextField(
                    value = textoBusqueda,
                    onValueChange = { textoBusqueda = it },
                    placeholder = { Text("Buscar producto...") },
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = { Icon(Icons.Default.Search, "Buscar") },
                    shape = RoundedCornerShape(8.dp),
                    colors = TextFieldDefaults.outlinedTextFieldColors(containerColor = Color.White)
                )
            }

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                if (listaProductos.isEmpty()) {
                    item { Text("Cargando productos...") }
                }

                items(productosFiltrados) { producto ->
                    ProductCard(
                        product = producto,
                        onCardClick = { onProductClick(producto) }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductCard(product: Producto, onCardClick: () -> Unit) {
    // ASIGNACIÓN DE FOTOS POR ID (Actualizado con 7 y 8)
    val imageRes = when(product.id) {
        "1" -> R.drawable.mebermic
        "2" -> R.drawable.nexgard
        "3" -> R.drawable.cotonitos
        "4" -> R.drawable.regepipel
        "5" -> R.drawable.artritabs
        "6" -> R.drawable.nexgard11
        "7" -> R.drawable.simparica
        "8" -> R.drawable.shampoo
        else -> R.drawable.nexgard
    }

    Card(
        modifier = Modifier.fillMaxWidth().clickable { onCardClick() },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = product.nombre,
                modifier = Modifier.fillMaxWidth().height(140.dp),
                contentScale = ContentScale.Crop
            )
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = product.nombre,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2
                )
                Text(
                    text = product.descripcion,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray,
                    maxLines = 2
                )
                // Solo mostramos precio si la lista no está vacía
                if (product.precios.isNotEmpty()) {
                    Text(
                        text = "Desde ${product.precios.first().precio}",
                        style = MaterialTheme.typography.titleSmall,
                        color = petSafe,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}