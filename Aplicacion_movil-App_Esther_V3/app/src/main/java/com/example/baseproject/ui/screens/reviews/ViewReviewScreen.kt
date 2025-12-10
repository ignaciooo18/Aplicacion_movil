package com.example.baseproject.ui.screens.reviews

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.baseproject.R

data class Review(
    val nombreMascota: String,
    val raza: String,
    val dueno: String,
    val doctor: String,
    val calificacion: Float,
    val comentario: String,
    val imagen: Int
)

@Composable
fun RatingBar(rating: Float) {
    Row {
        for (i in 1..5) {
            Icon(
                imageVector = if (i <= rating) Icons.Default.Star else Icons.Default.StarBorder,
                contentDescription = null,
                tint = Color(0xFFFFD700),
                modifier = Modifier.size(22.dp)
            )
        }
    }
}

@Composable
fun ReviewCard(
    review: Review,
    onEdit: () -> Unit = {},
    onDelete: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .border(3.dp, Color(0xFF4CAF50), MaterialTheme.shapes.large)
            .background(Color.White)
            .padding(16.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            TextButton(onClick = onEdit) {
                Icon(Icons.Default.Edit, contentDescription = null, tint = Color(0xFF1976D2))
                Text("Editar", color = Color(0xFF1976D2))
            }
            TextButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, contentDescription = null, tint = Color.Red)
                Text("Eliminar", color = Color.Red)
            }
        }

        Image(
            painter = painterResource(id = review.imagen),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .height(190.dp)
                .fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        Text(
            text = "${review.nombreMascota} (${review.raza})",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(Modifier.height(10.dp))

        Text("Dueño: ${review.dueno}", fontWeight = FontWeight.SemiBold)
        Text("Doctor: ${review.doctor}", fontWeight = FontWeight.SemiBold)

        Spacer(Modifier.height(12.dp))

        Text("Calificación:", fontWeight = FontWeight.Bold)
        RatingBar(review.calificacion)

        Spacer(Modifier.height(12.dp))

        Divider(
            modifier = Modifier.fillMaxWidth(),
            thickness = 1.dp,
            color = Color.LightGray
        )

        Spacer(Modifier.height(12.dp))

        Text(
            text = "\"${review.comentario}\"",
            fontStyle = FontStyle.Italic,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun VerResenasScreen() {

    val lista = listOf(
        Review(
            nombreMascota = "Rex",
            raza = "Pastor Alemán",
            dueno = "Carlos",
            doctor = "Dr. Carlos Varela",
            calificacion = 5f,
            comentario = "Una excelente atención. La doctora fue muy amable.",
            imagen = R.drawable.pastor_aleman
        ),
        Review(
            nombreMascota = "Coco",
            raza = "Poodle",
            dueno = "María",
            doctor = "Dra. Laura Ramírez",
            calificacion = 4f,
            comentario = "Muy buen doctor, profesional y amable.",
            imagen = R.drawable.poodle
        ),
        Review(
            nombreMascota = "Lola",
            raza = "Golden Retriever",
            dueno = "Ana",
            doctor = "Dr. Carlos Varela",
            calificacion = 4f,
            comentario = "Recomendado al 100%.",
            imagen = R.drawable.golden_retriever
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFD3EDE2))
            .padding(16.dp)
    ) {

        Button(
            onClick = {},
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF4CAF50)
            )
        ) {
            Text(
                text = "Subir reseña",
                fontSize = 18.sp,
                color = Color.White
            )
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFD3EDE2)),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(lista) { review ->
                ReviewCard(
                    review = review
                )
            }
        }
    }
}





