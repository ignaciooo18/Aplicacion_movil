package com.example.baseproject.data

import com.google.firebase.firestore.FirebaseFirestore
import com.example.baseproject.model.Veterinario
import kotlinx.coroutines.tasks.await

class VeterinaryRepository {

    // Instancia de la base de datos
    private val db = FirebaseFirestore.getInstance()

    // Función para obtener la lista de veterinarios desde la nube
    suspend fun getVeterinarios(): List<Veterinario> {
        return try {
            // "veterinarios" será el nombre de la colección en Firebase
            val snapshot = db.collection("veterinarios").get().await()
            // Convertimos los documentos JSON a objetos Kotlin
            snapshot.toObjects(Veterinario::class.java)
        } catch (e: Exception) {
            emptyList() // Si falla, devolvemos lista vacía
        }
    }
}