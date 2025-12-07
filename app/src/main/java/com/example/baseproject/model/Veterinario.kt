package com.example.baseproject.model

data class Veterinario(
    val id: String = "",
    val nombre: String = "",
    val especialidad: String = "",
    val descripcion: String = "",
    val direccion: String = "",
    val calificacion: Double = 0.0,
    val totalResenas: Int = 0,
    // Este campo lo dejamos opcional por si a futuro usas fotos de internet,
    // pero ahora usaremos las locales según el ID.
    val imagenUrl: String = ""
)