package com.example.baseproject.model

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class StorePriceTest {

    @Test
    fun `storePrice se crea correctamente`() {
        val sp = StorePrice(
            nombreTienda = "Tienda A",
            precio = "$5000",
            latitud = 1.0,
            longitud = 2.0
        )

        assertEquals("Tienda A", sp.nombreTienda)
        assertEquals("$5000", sp.precio)
        assertEquals(1.0, sp.latitud)
        assertEquals(2.0, sp.longitud)
    }
}
