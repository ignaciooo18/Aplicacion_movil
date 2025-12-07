package com.example.baseproject.data

import com.example.baseproject.model.Producto
import com.google.firebase.firestore.FirebaseFirestore

class ProductRepository(mockFirestore: FirebaseFirestore) {

    private val firestore = FirebaseFirestore.getInstance()
    private val collection = firestore.collection("productos")

    fun getProductos(): List<Producto> {
        return try {
            val task = collection.get()
            val snapshot = task.result
            snapshot?.toObjects(Producto::class.java) ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }
}
