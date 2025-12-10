package com.example.baseproject.ui.screens.veterinariodet

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.baseproject.ui.viewmodel.VeterinarioViewModel
import com.example.baseproject.R
import com.example.baseproject.ui.theme.petSafe
import java.text.SimpleDateFormat
import java.util.*

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VeterinarioDetalleScreen(
    vetId: String,
    onBackClick: () -> Unit,
    viewModel: VeterinarioViewModel = viewModel()
) {
    // Buscamos al veterinario específico en la lista cargada
    val listaVeterinarios by viewModel.veterinarios.collectAsState()
    val vet = listaVeterinarios.find { it.id == vetId }

    // Variables para el formulario
    var fecha by remember { mutableStateOf("") }
    var hora by remember { mutableStateOf("") }
    var mostrarDialogo by remember { mutableStateOf(false) }
    var mensajeDialogo by remember { mutableStateOf("") }

    // Si aún no carga o no existe, mostramos cargando
    if (vet == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
            Text("Cargando información...") // <--- Solución segura
        }
        return
    }

    // TRUCO DE FOTO: Mismo mapeo que en la lista
    val imagenReal = when(vet.id) {
        "1" -> R.drawable.veterinario
        "2" -> R.drawable.veterinario_5to
        "3" -> R.drawable.veterinario_carlos
        "4" -> R.drawable.veterinaria_valeria
        "5" -> R.drawable.enfermera_mariana
        "6" -> R.drawable.enfermera_ultima
        else -> R.drawable.veterinario
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(vet.nombre, color = Color.White) },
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
                .padding(paddingValues)
                .fillMaxSize()
                .background(Color(0xFFF0F0F0)) // Fondo Gris Claro
                .verticalScroll(rememberScrollState())
        ) {
            // Imagen Grande
            Image(
                painter = painterResource(id = imagenReal),
                contentDescription = null,
                modifier = Modifier.fillMaxWidth().height(250.dp),
                contentScale = ContentScale.Crop
            )

            // Datos del veterinario
            Column(modifier = Modifier.padding(16.dp)) {
                // CORRECCIÓN: Color.Black para que se vea sobre el fondo claro
                Text(
                    text = vet.nombre,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

                Text(
                    text = vet.especialidad,
                    style = MaterialTheme.typography.titleMedium,
                    color = petSafe // Usamos el color de tu tema (verde/azul)
                )

                Spacer(modifier = Modifier.height(8.dp))

                // CORRECCIÓN: Título en Negro
                Text(
                    text = "Sobre el especialista:",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

                // CORRECCIÓN: Descripción en Negro
                Text(
                    text = vet.descripcion,
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.Black
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Estos ya se veían bien o regular, los aseguramos
                Text(
                    text = "Ubicación: ${vet.direccion}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.DarkGray
                )
                Text(
                    text = "Calificación: ${vet.calificacion} ⭐ (${vet.totalResenas} reseñas)",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Black
                )
            }

            Divider(modifier = Modifier.padding(horizontal = 16.dp))

            // Formulario de Cita
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                // CORRECCIÓN: Título en Negro
                Text(
                    text = "Reservar Cita",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.Black
                )

                OutlinedTextField(
                    value = fecha,
                    onValueChange = { fecha = it },
                    label = { Text("Fecha (2025-MM-DD)") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.outlinedTextFieldColors(
                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Black
                    )
                )
                OutlinedTextField(
                    value = hora,
                    onValueChange = { hora = it },
                    label = { Text("Hora (HH:MM)") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.outlinedTextFieldColors(
                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Black
                    )
                )
                Button(
                    onClick = {
                        mensajeDialogo = "Cita reservada con éxito con ${vet.nombre}"
                        mostrarDialogo = true
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Confirmar Reserva")
                }
            }
        }

        // Diálogo de confirmación
        if (mostrarDialogo) {
            AlertDialog(
                onDismissRequest = { mostrarDialogo = false },
                confirmButton = { Button(onClick = { mostrarDialogo = false }) { Text("OK") } },
                title = { Text("Mensaje") },
                text = { Text(mensajeDialogo) }
            )
        }
    }
}