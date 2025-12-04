package com.example.baseproject.ui.screens.inicio

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.baseproject.ui.theme.BaseProjectTheme
import com.example.baseproject.ui.theme.petSafe

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InicioScreen(
    onReviewsClick: () -> Unit,
    onVetsClick: () -> Unit,
    onProductsClick: () -> Unit,
    onLoginClick: () -> Unit
) {
    var showMenu by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Pet Society", color = Color.White) },
                actions = {
                    IconButton(onClick = { showMenu = !showMenu }) {
                        Icon(
                            Icons.Default.MoreVert,
                            contentDescription = "Más opciones",
                            tint = Color.White
                        )
                    }
                    DropdownMenu(
                        expanded = showMenu,
                        onDismissRequest = { showMenu = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("Mi Perfil") },
                            onClick = {} // Aquí conectaremos el perfil real luego
                        )
                        DropdownMenuItem(
                            text = { Text("Cerrar Sesión") },
                            onClick = onLoginClick
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = petSafe
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. Mensaje de Bienvenida
            item {
                Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                    Text(
                        text = "¡Hola!",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "¿Qué necesitas para tu mascota hoy?",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.Gray
                    )
                }
            }

            // 2. Accesos Rápidos (Solo lo que funciona)
            item {
                Text(
                    text = "Accesos Rápidos",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp)
                ) {
                    item {
                        QuickAccessItem("Veterinarios", Icons.Default.LocalHospital, onVetsClick)
                    }
                    item {
                        QuickAccessItem("Tienda", Icons.Default.ShoppingCart, onProductsClick)
                    }
                    item {
                        QuickAccessItem("Reseñas", Icons.Default.RateReview, onReviewsClick)
                    }
                }
            }

            item { Divider(modifier = Modifier.padding(vertical = 8.dp)) }

            // 3. Muro de Noticias (Grid)
            item {
                Text(
                    text = "Novedades destacadas",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            item {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.height(500.dp)
                ) {
                    item { ReviewCard(onClick = onReviewsClick) }
                    item { VetRatingCard(onClick = onVetsClick) }
                    item { ProductDiscountCard(onClick = onProductsClick) }
                    item { ReviewCard2(onClick = onReviewsClick) } // Otra reseña diferente
                }
            }
        }
    }
}

// --- COMPONENTES AUXILIARES ---

@Composable
fun QuickAccessItem(text: String, icon: ImageVector, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onClick() }
    ) {
        Surface(
            shape = CircleShape,
            color = MaterialTheme.colorScheme.primaryContainer,
            modifier = Modifier.size(60.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = icon,
                    contentDescription = text,
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.size(30.dp)
                )
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = text, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun ReviewCard(onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().height(200.dp)
    ) {
        Column(modifier = Modifier.fillMaxHeight().padding(12.dp)) {
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.AccountCircle, contentDescription = "Usuario", modifier = Modifier.size(24.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Ana M.", style = MaterialTheme.typography.titleSmall)
                }
                Spacer(Modifier.height(8.dp))
                // TEXTO CORREGIDO: Ya no habla de paseadores
                Text(
                    text = "\"¡Excelente atención en la Clínica Sanitos!\"",
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 3,
                )
            }
            Text(text = "Leer más", color = petSafe, style = MaterialTheme.typography.labelLarge, modifier = Modifier.align(Alignment.End).clickable(onClick = onClick))
        }
    }
}

@Composable
private fun ReviewCard2(onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().height(200.dp)
    ) {
        Column(modifier = Modifier.fillMaxHeight().padding(12.dp)) {
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.AccountCircle, contentDescription = "Usuario", modifier = Modifier.size(24.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Carlos R.", style = MaterialTheme.typography.titleSmall)
                }
                Spacer(Modifier.height(8.dp))
                // TEXTO NUEVO
                Text(
                    text = "\"Compré comida y llegó súper rápido.\"",
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 3,
                )
            }
            Text(text = "Leer más", color = petSafe, style = MaterialTheme.typography.labelLarge, modifier = Modifier.align(Alignment.End).clickable(onClick = onClick))
        }
    }
}

@Composable
private fun VetRatingCard(onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().height(200.dp)
    ) {
        Column(modifier = Modifier.fillMaxHeight().padding(12.dp)) {
            Column(modifier = Modifier.weight(1f)) {
                Text("Dr. Juan Pérez", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    val starColor = Color(0xFFFFC107)
                    repeat(5) { Icon(Icons.Filled.Star, contentDescription = null, tint = starColor, modifier = Modifier.size(16.dp)) }
                }
                Spacer(Modifier.height(4.dp))
                Text("Especialista recomendado", style = MaterialTheme.typography.bodySmall)
            }
            Text(text = "Ver Perfil", color = petSafe, style = MaterialTheme.typography.labelLarge, modifier = Modifier.align(Alignment.End).clickable(onClick = onClick))
        }
    }
}

@Composable
private fun ProductDiscountCard(onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().height(200.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
    ) {
        Column(modifier = Modifier.fillMaxHeight().padding(12.dp)) {
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
                Text("¡Oferta!", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.onTertiaryContainer)
                Text("Shampoo", style = MaterialTheme.typography.bodyMedium)
                Text("$5.990", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            }
            Text(text = "Comprar", color = MaterialTheme.colorScheme.onTertiaryContainer, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, modifier = Modifier.align(Alignment.End).clickable(onClick = onClick))
        }
    }
}