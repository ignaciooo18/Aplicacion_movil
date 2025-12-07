package com.example.baseproject.model

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe
import io.kotest.matchers.shouldNotBe
import io.kotest.matchers.collections.shouldBeEmpty
import io.kotest.matchers.collections.shouldContain
import io.kotest.matchers.collections.shouldHaveSize
import io.kotest.matchers.string.shouldContain

class ProductoTest : StringSpec({

    "Producto con constructor por defecto debe tener id vacío" {
        val producto = Producto()
        producto.id shouldBe ""
    }

    "Producto con constructor por defecto debe tener nombre vacío" {
        val producto = Producto()
        producto.nombre shouldBe ""
    }

    "Producto con constructor por defecto debe tener descripcion vacía" {
        val producto = Producto()
        producto.descripcion shouldBe ""
    }

    "Producto con constructor por defecto debe tener lista de precios vacía" {
        val producto = Producto()
        producto.precios.shouldBeEmpty()
    }

    "Producto con constructor por defecto debe tener imagenUrl vacía" {
        val producto = Producto()
        producto.imagenUrl shouldBe ""
    }

    "Producto debe asignar id correctamente" {
        val producto = Producto(id = "prod123")
        producto.id shouldBe "prod123"
    }

    "Producto debe asignar nombre correctamente" {
        val producto = Producto(nombre = "Shampoo para perros")
        producto.nombre shouldBe "Shampoo para perros"
    }

    "Producto debe asignar descripcion correctamente" {
        val producto = Producto(descripcion = "Shampoo hipoalergénico")
        producto.descripcion shouldBe "Shampoo hipoalergénico"
    }

    "Producto debe asignar imagenUrl correctamente" {
        val producto = Producto(imagenUrl = "https://example.com/imagen.jpg")
        producto.imagenUrl shouldBe "https://example.com/imagen.jpg"
    }

    "Producto debe asignar lista de precios correctamente" {
        val precios = listOf(
            StorePrice("Tienda A", "10000", "url1"),
            StorePrice("Tienda B", "12000", "url2")
        )
        val producto = Producto(precios = precios)
        producto.precios shouldHaveSize 2
    }

    "Producto puede tener múltiples precios" {
        val precios = listOf(
            StorePrice("Tienda 1", "5000", "url1"),
            StorePrice("Tienda 2", "6000", "url2"),
            StorePrice("Tienda 3", "7000", "url3")
        )
        val producto = Producto(precios = precios)
        producto.precios shouldHaveSize 3
    }

    "Producto puede no tener precios" {
        val producto = Producto(precios = emptyList())
        producto.precios.shouldBeEmpty()
    }

    "Producto debe mantener el orden de los precios" {
        val precio1 = StorePrice("Tienda A", "5000", "url1")
        val precio2 = StorePrice("Tienda B", "6000", "url2")
        val producto = Producto(precios = listOf(precio1, precio2))
        producto.precios[0] shouldBe precio1
        producto.precios[1] shouldBe precio2
    }

    "Producto puede acceder al primer precio si existe" {
        val precio = StorePrice("Tienda A", "5000", "url1")
        val producto = Producto(precios = listOf(precio))
        producto.precios.firstOrNull() shouldBe precio
    }

    "Producto retorna null si no hay precios al buscar el primero" {
        val producto = Producto(precios = emptyList())
        producto.precios.firstOrNull() shouldBe null
    }

    // ============ TESTS DE COPY ============

    "Producto copy debe cambiar solo el id" {
        val original = Producto(id = "1", nombre = "Producto A")
        val copia = original.copy(id = "2")
        copia.id shouldBe "2"
        copia.nombre shouldBe "Producto A"
    }

    "Producto copy debe cambiar solo el nombre" {
        val original = Producto(id = "1", nombre = "Producto A")
        val copia = original.copy(nombre = "Producto B")
        copia.id shouldBe "1"
        copia.nombre shouldBe "Producto B"
    }

    "Producto copy debe cambiar solo la descripción" {
        val original = Producto(descripcion = "Desc A")
        val copia = original.copy(descripcion = "Desc B")
        copia.descripcion shouldBe "Desc B"
    }

    "Producto copy debe cambiar solo la imagenUrl" {
        val original = Producto(imagenUrl = "url1")
        val copia = original.copy(imagenUrl = "url2")
        copia.imagenUrl shouldBe "url2"
    }

    "Producto copy debe cambiar solo los precios" {
        val original = Producto(precios = emptyList())
        val nuevosPrecios = listOf(StorePrice("Tienda", "1000", "url"))
        val copia = original.copy(precios = nuevosPrecios)
        copia.precios shouldHaveSize 1
    }

    "Producto copy sin parámetros debe ser igual al original" {
        val original = Producto(id = "1", nombre = "Test")
        val copia = original.copy()
        copia shouldBe original
    }

    "Dos productos con mismo contenido deben ser iguales" {
        val producto1 = Producto(id = "1", nombre = "Test")
        val producto2 = Producto(id = "1", nombre = "Test")
        producto1 shouldBe producto2
    }

    "Dos productos con diferente id no deben ser iguales" {
        val producto1 = Producto(id = "1", nombre = "Test")
        val producto2 = Producto(id = "2", nombre = "Test")
        producto1 shouldNotBe producto2
    }

    "Dos productos con diferente nombre no deben ser iguales" {
        val producto1 = Producto(id = "1", nombre = "A")
        val producto2 = Producto(id = "1", nombre = "B")
        producto1 shouldNotBe producto2
    }

    "Producto debe ser igual a sí mismo" {
        val producto = Producto(id = "1")
        producto shouldBe producto
    }

    "Dos productos iguales deben tener mismo hashCode" {
        val producto1 = Producto(id = "1", nombre = "Test")
        val producto2 = Producto(id = "1", nombre = "Test")
        producto1.hashCode() shouldBe producto2.hashCode()
    }

    "Producto toString debe contener el id" {
        val producto = Producto(id = "123")
        producto.toString() shouldContain "123"
    }

    "Producto toString debe contener el nombre" {
        val producto = Producto(nombre = "Shampoo")
        producto.toString() shouldContain "Shampoo"
    }

    "Producto completo con todos los campos" {
        val precios = listOf(StorePrice("Tienda", "5000", "url"))
        val producto = Producto(
            id = "prod123",
            nombre = "Anti-pulgas",
            descripcion = "Efectivo contra pulgas y garrapatas",
            precios = precios,
            imagenUrl = "https://example.com/img.jpg"
        )
        producto.id shouldBe "prod123"
        producto.nombre shouldBe "Anti-pulgas"
        producto.descripcion shouldBe "Efectivo contra pulgas y garrapatas"
        producto.precios shouldHaveSize 1
        producto.imagenUrl shouldBe "https://example.com/img.jpg"
    }

    "Producto sin precios es válido" {
        val producto = Producto(
            id = "1",
            nombre = "Producto sin precios",
            precios = emptyList()
        )
        producto.precios.shouldBeEmpty()
    }

    "Producto puede tener nombre con caracteres especiales" {
        val producto = Producto(nombre = "Anti-pulgas Dr. Pet's 500ml")
        producto.nombre shouldBe "Anti-pulgas Dr. Pet's 500ml"
    }

    "Producto puede tener descripción larga" {
        val descripcionLarga = "A".repeat(500)
        val producto = Producto(descripcion = descripcionLarga)
        producto.descripcion.length shouldBe 500
    }

    "Producto puede tener URL de imagen con query params" {
        val url = "https://example.com/img.jpg?size=large&format=webp"
        val producto = Producto(imagenUrl = url)
        producto.imagenUrl shouldBe url
    }

    "Lista de productos puede contener múltiples productos" {
        val productos = listOf(
            Producto(id = "1", nombre = "A"),
            Producto(id = "2", nombre = "B"),
            Producto(id = "3", nombre = "C")
        )
        productos shouldHaveSize 3
    }

    "Lista de productos puede filtrarse por nombre" {
        val productos = listOf(
            Producto(id = "1", nombre = "Shampoo"),
            Producto(id = "2", nombre = "Collar"),
            Producto(id = "3", nombre = "Shampoo Premium")
        )
        val filtrados = productos.filter { it.nombre.contains("Shampoo") }
        filtrados shouldHaveSize 2
    }

    "Lista de productos puede ordenarse por nombre" {
        val productos = listOf(
            Producto(nombre = "C"),
            Producto(nombre = "A"),
            Producto(nombre = "B")
        )
        val ordenados = productos.sortedBy { it.nombre }
        ordenados[0].nombre shouldBe "A"
        ordenados[2].nombre shouldBe "C"
    }

    "Lista de productos puede buscar por id" {
        val productos = listOf(
            Producto(id = "1"),
            Producto(id = "2"),
            Producto(id = "3")
        )
        val encontrado = productos.find { it.id == "2" }
        encontrado?.id shouldBe "2"
    }

    "Lista de productos puede contar productos con precios" {
        val productos = listOf(
            Producto(precios = listOf(StorePrice("T", "100", "u"))),
            Producto(precios = emptyList()),
            Producto(precios = listOf(StorePrice("T", "200", "u")))
        )
        val conPrecios = productos.count { it.precios.isNotEmpty() }
        conPrecios shouldBe 2
    }

    "Lista de productos puede verificar si alguno tiene una palabra en el nombre" {
        val productos = listOf(
            Producto(nombre = "Shampoo"),
            Producto(nombre = "Collar")
        )
        val tieneShampoo = productos.any { it.nombre.contains("Shampoo") }
        tieneShampoo shouldBe true
    }

    "Lista de productos puede obtener todos los nombres" {
        val productos = listOf(
            Producto(nombre = "A"),
            Producto(nombre = "B"),
            Producto(nombre = "C")
        )
        val nombres = productos.map { it.nombre }
        nombres shouldContain "A"
        nombres shouldContain "B"
        nombres shouldContain "C"
    }

    "Lista de productos vacía es válida" {
        val productos = emptyList<Producto>()
        productos.shouldBeEmpty()
    }

    "Lista de productos puede agruparse por primera letra del nombre" {
        val productos = listOf(
            Producto(nombre = "Aspirina"),
            Producto(nombre = "Antibiótico"),
            Producto(nombre = "Banditas")
        )
        val agrupados = productos.groupBy { it.nombre.first() }
        agrupados['A']?.shouldHaveSize(2)
        agrupados['B']?.shouldHaveSize(1)
    }
})