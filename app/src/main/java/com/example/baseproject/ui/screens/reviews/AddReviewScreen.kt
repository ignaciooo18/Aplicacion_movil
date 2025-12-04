package com.example.baseproject.ui.screens.reviews

import android.Manifest
import android.net.Uri
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.baseproject.ui.theme.BaseProjectTheme
import com.example.baseproject.ui.theme.petSafe
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState

// Opciones de doctores
val mockDoctors = listOf("Dr. Smith", "Dr. Johnson", "Dr. Álvarez")

@OptIn(ExperimentalMaterial3Api::class, ExperimentalPermissionsApi::class)
@Composable
fun AddReviewScreen(
    onSubmitReview: (petName: String, ownerName: String, doctor: String, rating: Int, comment: String) -> Unit,
    onCancel: () -> Unit,
    onLogoutClick: () -> Unit,
    onOpenDrawer: () -> Unit,
    onSelectFile: () -> Unit // Este parámetro se mantiene pero no lo usaremos directamente
) {
    // Estados del formulario
    var petName by remember { mutableStateOf("") }
    var petBreed by remember { mutableStateOf("") }
    var ownerName by remember { mutableStateOf("") }
    var comment by remember { mutableStateOf("") }
    var rating by remember { mutableStateOf(0) }
    var selectedDoctor by remember { mutableStateOf(mockDoctors.firstOrNull() ?: "Selecciona un doctor") }
    var showConfirmationDialog by remember { mutableStateOf(false) }

    // Estado para guardar la foto seleccionada (Visual)
    var selectedImageUri by remember { mutableStateOf<Uri?>(null) }

    val isFormValid = petName.isNotEmpty() && ownerName.isNotEmpty() && rating > 0 && comment.isNotEmpty()

    // ------------------------------------------------------------------
    // 1. LÓGICA DE PERMISOS INTELIGENTE (LA CORRECCIÓN)
    // ------------------------------------------------------------------

    // Detectamos si es Android 13+ (Tiramisu) o anterior
    val permissionToRequest = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        Manifest.permission.READ_MEDIA_IMAGES
    } else {
        Manifest.permission.READ_EXTERNAL_STORAGE
    }

    // Estado del permiso
    val galleryPermissionState = rememberPermissionState(permission = permissionToRequest)

    // 2. LANZADOR DE GALERÍA (Ahora vive aquí para poder recibir el resultado)
    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        selectedImageUri = uri // Guardamos la URI para mostrar que se seleccionó
    }

    fun clearForm() {
        petName = ""
        petBreed = ""
        ownerName = ""
        comment = ""
        rating = 0
        selectedDoctor = mockDoctors.firstOrNull() ?: "Selecciona un doctor"
        selectedImageUri = null
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Subir Reseña", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = onOpenDrawer) {
                        Icon(Icons.Default.Menu, contentDescription = "Abrir menú lateral", tint = Color.White)
                    }
                },
                actions = {
                    TextButton(onClick = onLogoutClick) {
                        Text("Cerrar sesión", color = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = petSafe)
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Card(modifier = Modifier.fillMaxWidth(), elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Formulario de Reseña", style = MaterialTheme.typography.headlineSmall, modifier = Modifier.padding(bottom = 16.dp))
                        Text("Imagen de tu Mascota", style = MaterialTheme.typography.labelSmall, modifier = Modifier.align(Alignment.Start))

                        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                            // Feedback visual si seleccionó imagen
                            Text(
                                text = if (selectedImageUri != null) "¡Imagen seleccionada!" else "Ningún archivo seleccionado",
                                style = MaterialTheme.typography.bodyMedium,
                                color = if (selectedImageUri != null) petSafe else Color.Gray,
                                modifier = Modifier.weight(1f).padding(end = 8.dp)
                            )

                            // 3. BOTÓN CON VERIFICACIÓN DE PERMISO
                            Button(onClick = {
                                if (galleryPermissionState.status.isGranted) {
                                    // Si ya tiene permiso -> Abre galería
                                    galleryLauncher.launch("image/*")
                                } else {
                                    // Si no tiene permiso -> Pide permiso (Sale el aviso del sistema)
                                    galleryPermissionState.launchPermissionRequest()
                                }
                            }) {
                                Text("Seleccionar archivo")
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                            OutlinedTextField(value = petName, onValueChange = { petName = it }, label = { Text("Nombre de la Mascota") }, keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words), modifier = Modifier.weight(1f))
                            OutlinedTextField(value = petBreed, onValueChange = { petBreed = it }, label = { Text("Raza de la Mascota") }, keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words), modifier = Modifier.weight(1f))
                        }
                        OutlinedTextField(value = ownerName, onValueChange = { ownerName = it }, label = { Text("Nombre del Dueño") }, keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words), modifier = Modifier.fillMaxWidth())
                        Spacer(modifier = Modifier.height(16.dp))
                        DoctorDropdown(doctors = mockDoctors, selectedDoctor = selectedDoctor, onDoctorSelected = { selectedDoctor = it })
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("Tu Calificación", style = MaterialTheme.typography.bodyLarge)
                        RatingSelector(rating = rating) { newRating -> rating = newRating }
                        Spacer(modifier = Modifier.height(16.dp))
                        OutlinedTextField(value = comment, onValueChange = { comment = it }, label = { Text("Comentarios") }, minLines = 4, maxLines = 8, keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences), modifier = Modifier.fillMaxWidth())
                        Spacer(modifier = Modifier.height(24.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Button(
                                onClick = {
                                    onSubmitReview(petName, ownerName, selectedDoctor, rating, comment)
                                    showConfirmationDialog = true
                                },
                                enabled = isFormValid,
                                colors = ButtonDefaults.buttonColors(containerColor = petSafe),
                                modifier = Modifier.weight(1f).padding(end = 8.dp)
                            ) { Text("Subir Reseña") }
                            OutlinedButton(onClick = onCancel, modifier = Modifier.weight(1f).padding(start = 8.dp)) { Text("Cancelar") }
                        }
                    }
                }
            }
        }
    }

    if (showConfirmationDialog) {
        AlertDialog(
            onDismissRequest = { showConfirmationDialog = false },
            title = { Text("¡Éxito!") },
            text = { Text("Tu reseña ha sido añadida correctamente.") },
            confirmButton = {
                Button(onClick = {
                    showConfirmationDialog = false
                    clearForm()
                }) { Text("Aceptar") }
            }
        )
    }
}

// --- Componentes auxiliares (Sin cambios) ---

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DoctorDropdown(doctors: List<String>, selectedDoctor: String, onDoctorSelected: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = !expanded }, modifier = Modifier.fillMaxWidth()) {
        OutlinedTextField(value = selectedDoctor, onValueChange = {}, label = { Text("Doctor que lo atendió") }, readOnly = true, trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) }, modifier = Modifier.menuAnchor().fillMaxWidth())
        ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            doctors.forEach { doctor ->
                DropdownMenuItem(text = { Text(doctor) }, onClick = {
                    onDoctorSelected(doctor)
                    expanded = false
                })
            }
        }
    }
}

@Composable
fun RatingSelector(rating: Int, onRatingChange: (Int) -> Unit) {
    Row(horizontalArrangement = Arrangement.Center, modifier = Modifier.padding(vertical = 8.dp)) {
        repeat(5) { index ->
            val starValue = index + 1
            val isFilled = starValue <= rating
            IconButton(onClick = { onRatingChange(starValue) }) {
                Icon(imageVector = if (isFilled) Icons.Filled.Star else Icons.Filled.StarBorder, contentDescription = "Star $starValue", tint = if (isFilled) Color(0xFFFFC107) else Color.Gray, modifier = Modifier.size(32.dp))
            }
        }
    }
}