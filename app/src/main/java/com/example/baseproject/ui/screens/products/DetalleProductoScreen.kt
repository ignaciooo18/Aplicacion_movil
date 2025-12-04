package com.example.baseproject.ui.screens.products

import android.Manifest
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.baseproject.ui.theme.petSafe
import com.example.baseproject.ui.viewmodel.ProductViewModel
import com.example.baseproject.R
import com.example.baseproject.model.StorePrice
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState

@OptIn(ExperimentalMaterial3Api::class, ExperimentalPermissionsApi::class)
@Composable
fun DetalleProductoScreen(
    productId: String,
    onBackClick: () -> Unit,
    viewModel: ProductViewModel = viewModel()
) {
    val listaProductos by viewModel.productos.collectAsState()
    val product = listaProductos.find { it.id == productId }
    val context = LocalContext.current

    // Estado: Qué tienda quiere ver el usuario en el mapa
    var tiendaParaMapa by remember { mutableStateOf<StorePrice?>(null) }

    // --- PERMISO DE UBICACIÓN ---
    val locationPermissionState = rememberPermissionState(
        permission = Manifest.permission.ACCESS_FINE_LOCATION
    )

    // --- EFECTO: ABRIR MAPA AL OBTENER PERMISO ---
    LaunchedEffect(locationPermissionState.status.isGranted) {
        if (locationPermissionState.status.isGranted && tiendaParaMapa != null) {
            val tienda = tiendaParaMapa!!

            // Verificamos si tiene coordenadas válidas
            if (tienda.latitud != 0.0 && tienda.longitud != 0.0) {
                // INTENT para abrir Google Maps
                val gmmIntentUri = Uri.parse("geo:0,0?q=${tienda.latitud},${tienda.longitud}(${tienda.nombreTienda})")
                val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
                mapIntent.setPackage("com.google.android.apps.maps")

                try {
                    context.startActivity(mapIntent)
                } catch (e: Exception) {
                    // Si falla (no tiene Maps), abrir en navegador
                    val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com/maps/search/?api=1&query=${tienda.latitud},${tienda.longitud}"))
                    context.startActivity(browserIntent)
                }
            } else {
                Toast.makeText(context, "Esta tienda no tiene ubicación registrada", Toast.LENGTH_SHORT).show()
            }
            tiendaParaMapa = null // Reseteamos
        }
    }

    if (product == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Cargando...")
        }
        return
    }

    // ASIGNACIÓN DE FOTOS POR ID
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

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(product.nombre, color = Color.White) },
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
                .background(Color(0xFFB8E6D5))
                .verticalScroll(rememberScrollState())
        ) {

            // Tarjeta Superior (Foto)
            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth()
                    .shadow(6.dp, shape = RoundedCornerShape(12.dp))
                    .background(Color.White, RoundedCornerShape(12.dp))
                    .padding(20.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(id = imageRes),
                        contentDescription = product.nombre,
                        modifier = Modifier.size(120.dp),
                        contentScale = ContentScale.Crop
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(product.nombre, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(product.descripcion, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Sección de Comparación
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                Text(
                    "Comparar Precios",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2C3E50)
                )

                Spacer(modifier = Modifier.height(8.dp))

                if (product.precios.isEmpty()) {
                    // MENSAJE PARA PRODUCTOS 3 AL 8 (Sin precios)
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color.White)
                    ) {
                        Text(
                            "No hay comparativa de precios disponible para este producto por el momento.",
                            modifier = Modifier.padding(16.dp),
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.Gray
                        )
                    }
                } else {
                    // LISTA PARA PRODUCTOS 1 Y 2 (Con precios y mapa)
                    Text(
                        "Revisa la ubicación para encontrar la tienda más cercana.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.DarkGray
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    product.precios.forEach { storePrice ->
                        Card(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            elevation = CardDefaults.cardElevation(2.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp).fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(storePrice.nombreTienda, fontWeight = FontWeight.Bold)
                                    Text(storePrice.precio, color = petSafe, fontWeight = FontWeight.Bold)
                                }

                                Button(
                                    onClick = {
                                        tiendaParaMapa = storePrice
                                        // Pedimos permiso si no lo tiene
                                        if (!locationPermissionState.status.isGranted) {
                                            locationPermissionState.launchPermissionRequest()
                                        }
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF28A745))
                                ) {
                                    Icon(Icons.Default.LocationOn, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Ver Mapa")
                                }
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}