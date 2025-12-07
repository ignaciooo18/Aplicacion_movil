package com.example.baseproject.utils

import com.example.baseproject.model.StorePrice
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols

object PriceCalculator {

    fun parsePrecio(precio: String): Double? {
        return try {
            val limpio = precio
                .replace("$", "")
                .replace(".", "")
                .replace(",", ".")
                .trim()
            limpio.toDoubleOrNull()
        } catch (e: Exception) {
            null
        }
    }

    fun formatPrecio(precio: Double): String {
        val symbols = DecimalFormatSymbols().apply {
            groupingSeparator = '.'
            decimalSeparator = ','
        }

        val formatter = DecimalFormat("#,###", symbols)

        return "$" + formatter.format(precio)
    }


    fun encontrarPrecioMinimo(precios: List<StorePrice>): StorePrice? {
        if (precios.isEmpty()) return null

        return precios.minByOrNull {
            parsePrecio(it.precio) ?: Double.MAX_VALUE
        }
    }

    fun encontrarPrecioMaximo(precios: List<StorePrice>): StorePrice? {
        if (precios.isEmpty()) return null

        return precios.maxByOrNull {
            parsePrecio(it.precio) ?: Double.MIN_VALUE
        }
    }

    fun calcularPrecioPromedio(precios: List<StorePrice>): Double? {
        if (precios.isEmpty()) return null

        val preciosValidos = precios.mapNotNull { parsePrecio(it.precio) }
        if (preciosValidos.isEmpty()) return null

        return preciosValidos.average()
    }

    fun calcularAhorro(precios: List<StorePrice>): Double? {
        val minimo = encontrarPrecioMinimo(precios)?.let { parsePrecio(it.precio) }
        val maximo = encontrarPrecioMaximo(precios)?.let { parsePrecio(it.precio) }

        return if (minimo != null && maximo != null) {
            maximo - minimo
        } else null
    }

    fun calcularPorcentajeAhorro(precioOriginal: Double, precioDescuento: Double): Double {
        if (precioOriginal <= 0) return 0.0
        return ((precioOriginal - precioDescuento) / precioOriginal) * 100
    }

    fun aplicarDescuento(precio: Double, porcentajeDescuento: Double): Double {
        if (porcentajeDescuento < 0 || porcentajeDescuento > 100) return precio
        return precio * (1 - porcentajeDescuento / 100)
    }

    fun calcularPrecioConIVA(precio: Double, iva: Double = 19.0): Double {
        if (precio < 0 || iva < 0) return precio
        return precio * (1 + iva / 100)
    }

    fun ordenarPorPrecioAscendente(precios: List<StorePrice>): List<StorePrice> {
        return precios.sortedBy { parsePrecio(it.precio) ?: Double.MAX_VALUE }
    }

    fun ordenarPorPrecioDescendente(precios: List<StorePrice>): List<StorePrice> {
        return precios.sortedByDescending { parsePrecio(it.precio) ?: Double.MIN_VALUE }
    }

    fun filtrarPorRango(
        precios: List<StorePrice>,
        minimo: Double,
        maximo: Double
    ): List<StorePrice> {
        return precios.filter {
            val precio = parsePrecio(it.precio)
            precio != null && precio in minimo..maximo
        }
    }

    fun compararPrecios(precio1: String, precio2: String): Double? {
        val p1 = parsePrecio(precio1)
        val p2 = parsePrecio(precio2)

        return if (p1 != null && p2 != null) {
            p1 - p2
        } else null
    }

    fun calcularAhorroPorCantidad(
        precioUnitario: Double,
        cantidad: Int,
        descuentoPorVolumen: Double = 0.0
    ): Double {
        val precioTotal = precioUnitario * cantidad
        return aplicarDescuento(precioTotal, descuentoPorVolumen)
    }

    fun estaDentroDelPresupuesto(precio: String, presupuesto: Double): Boolean {
        val precioNumerico = parsePrecio(precio) ?: return false
        return precioNumerico <= presupuesto
    }
}