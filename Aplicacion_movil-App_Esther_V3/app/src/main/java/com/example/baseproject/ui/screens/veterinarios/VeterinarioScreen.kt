package com.example.baseproject.ui.screens.veterinarios

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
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
import com.example.baseproject.model.Veterinario
import com.example.baseproject.ui.viewmodel.VeterinarioViewModel
import com.example.baseproject.R
import com.example.baseproject.ui.theme.petSafe

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VeterinarioScreen(
    onBackClick: () -> Unit,
    onVetClick: (String) -> Unit,
    viewModel: VeterinarioViewModel = viewModel()
) {
    // 1. Escuchamos los datos reales de Firebase
    val listaDesdeFirebase by viewModel.veterinarios.collectAsState()

    var textoBusqueda by remember { mutableStateOf("") }
    val colorFondo = Color(0xFFE0F2F1)

    // 2. Filtramos la lista según lo que escriba el usuario
    val veterinariosFiltrados = remember(textoBusqueda, listaDesdeFirebase) {
        if (textoBusqueda.isBlank()) {
            listaDesdeFirebase
        } else {
            listaDesdeFirebase.filter { vet ->
                vet.nombre.contains(textoBusqueda, ignoreCase = true) ||
                        vet.especialidad.contains(textoBusqueda, ignoreCase = true)
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Veterinarios", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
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
            // Buscador
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "Encuentra a tu veterinario",
                    style = MaterialTheme.typography.headlineSmall
                )
                OutlinedTextField(
                    value = textoBusqueda,
                    onValueChange = { textoBusqueda = it },
                    placeholder = { Text("Buscar por nombre o especialidad") },
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = { Icon(Icons.Default.Search, "") },
                    shape = RoundedCornerShape(8.dp),
                    colors = TextFieldDefaults.outlinedTextFieldColors(containerColor = Color.White)
                )
            }

            // Lista
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Mensaje si está cargando o no hay resultados
                if (listaDesdeFirebase.isEmpty()) {
                    item { Text("Cargando lista desde internet...", modifier = Modifier.padding(16.dp)) }
                } else if (veterinariosFiltrados.isEmpty() && textoBusqueda.isNotBlank()) {
                    item { Text("No se encontraron resultados.", modifier = Modifier.padding(16.dp)) }
                }

                items(veterinariosFiltrados) { veterinario ->
                    VeterinarioCard(
                        veterinario = veterinario,
                        onReservarClick = { onVetClick(veterinario.id) }
                    )
                }
            }
        }
    }
}

@Composable
fun VeterinarioCard(veterinario: Veterinario, onReservarClick: () -> Unit) {
    // TRUCO: Asignamos la foto local según el ID de Firebase
    val imagenReal = when(veterinario.id) {
        "1" -> R.drawable.veterinario
        "2" -> R.drawable.veterinario_5to
        "3" -> R.drawable.veterinario_carlos
        "4" -> R.drawable.veterinaria_valeria
        "5" -> R.drawable.enfermera_mariana
        "6" -> R.drawable.enfermera_ultima
        else -> R.drawable.veterinario // Foto por defecto
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column {
            Image(
                painter = painterResource(id = imagenReal),
                contentDescription = null,
                modifier = Modifier.fillMaxWidth().height(180.dp),
                contentScale = ContentScale.Crop
            )

            Column(modifier = Modifier.padding(16.dp)) {
                Text(veterinario.nombre, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text(veterinario.especialidad, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
                Spacer(modifier = Modifier.height(4.dp))
                // Descripción corta (máximo 2 líneas)
                Text(veterinario.descripcion, maxLines = 2, style = MaterialTheme.typography.bodySmall)

                Row(verticalAlignment = Alignment.CenterVertically) {
                    RatingBar(rating = veterinario.calificacion.toFloat())
                    Text(" ${veterinario.calificacion} (${veterinario.totalResenas})", style = MaterialTheme.typography.bodySmall)
                }

                Spacer(modifier = Modifier.height(8.dp))
                Button(onClick = onReservarClick, modifier = Modifier.fillMaxWidth()) {
                    Text("Ver Detalles")
                }
            }
        }
    }
}

@Composable
fun RatingBar(rating: Float) {
    Row {
        repeat(5) { index ->
            Icon(
                if (index < rating) Icons.Filled.Star else Icons.Filled.StarBorder,
                contentDescription = null,
                tint = Color(0xFFFFC107),
                modifier = Modifier.size(16.dp)
            )
        }
    }
}