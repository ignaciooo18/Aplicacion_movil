package com.example.baseproject.model

data class StorePrice(
    val nombreTienda: String = "",
    val precio: String = "",
    val urlTienda: String = "",
    // Coordenadas para el mapa (0.0 por defecto si no existen)
    val latitud: Double = 0.0,
    val longitud: Double = 0.0
)

data class Producto(
    val id: String = "",
    val nombre: String = "",
    val descripcion: String = "",
    // Lista de precios (puede estar vacía para productos simples)
    val precios: List<StorePrice> = emptyList(),
    val imagenUrl: String = ""
)