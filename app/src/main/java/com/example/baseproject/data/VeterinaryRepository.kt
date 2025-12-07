package com.example.baseproject.data

import com.example.baseproject.model.Veterinario
import com.google.firebase.firestore.FirebaseFirestore

class VeterinaryRepository(
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
) {
    fun getVeterinarios(): List<Veterinario> {
        return try {
            val result = firestore.collection("veterinarios")
                .get()
                .result

            result?.toObjects(Veterinario::class.java) ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }
}
