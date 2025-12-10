package com.example.baseproject.data

import com.google.firebase.firestore.FirebaseFirestore
import com.example.baseproject.model.Producto
import kotlinx.coroutines.tasks.await

class ProductRepository {
    private val db = FirebaseFirestore.getInstance()

    suspend fun getProductos(): List<Producto> {
        return try {
            // Buscamos la colección "productos"
            val snapshot = db.collection("productos").get().await()
            // Convertimos los documentos a objetos Kotlin
            snapshot.toObjects(Producto::class.java)
        } catch (e: Exception) {
            emptyList()
        }
    }
}