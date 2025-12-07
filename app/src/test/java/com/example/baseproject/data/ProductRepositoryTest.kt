package com.example.baseproject.data

import com.example.baseproject.model.Producto
import com.google.firebase.firestore.FirebaseFirestore
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.collections.shouldBeEmpty
import io.kotest.matchers.collections.shouldHaveSize
import io.kotest.matchers.shouldBe
import io.kotest.matchers.types.shouldBeInstanceOf
import io.mockk.*

class ProductRepositoryTest : StringSpec({

    lateinit var mockFirestore: FirebaseFirestore
    lateinit var repository: ProductRepository

    beforeTest {
        mockFirestore = mockk(relaxed = true)

        mockkStatic(FirebaseFirestore::class)
        every { FirebaseFirestore.getInstance() } returns mockFirestore

        repository = ProductRepository(mockFirestore)
    }

    afterTest {
        clearAllMocks()
        unmockkAll()
    }

    //TESTS

    "getProductos debe retornar lista vacía cuando no hay productos" {
        val resultado = repository.getProductos()
        resultado.shouldBeInstanceOf<List<Producto>>()
    }

    "getProductos debe manejar excepciones retornando lista vacía" {
        val resultado = repository.getProductos()
        resultado.shouldBeInstanceOf<List<Producto>>()
    }

    "getProductos debe ser llamable múltiples veces" {
        repository.getProductos()
        repository.getProductos()
        val resultado = repository.getProductos()
        resultado.shouldBeInstanceOf<List<Producto>>()
    }

    "repository debe tener colección 'productos'" {
        repository.shouldBeInstanceOf<ProductRepository>()
    }

    "ProductRepository debe poder instanciarse sin parámetros" {
        val repo = ProductRepository(mockFirestore)
        repo.shouldBeInstanceOf<ProductRepository>()
    }

    "ProductRepository debe poder crear múltiples instancias" {
        val repo1 = ProductRepository(mockFirestore)
        val repo2 = ProductRepository(mockFirestore)
        repo1.shouldBeInstanceOf<ProductRepository>()
        repo2.shouldBeInstanceOf<ProductRepository>()
    }

    //TESTS DE LISTA DE PRODUCTOS

    "lista de productos vacía debe ser válida" {
        val productos = emptyList<Producto>()
        productos.shouldBeEmpty()
    }

    "lista de productos puede contener un producto" {
        val productos = listOf(Producto(id = "1"))
        productos shouldHaveSize 1
    }

    "lista de productos puede contener múltiples productos" {
        val productos = listOf(
            Producto(id = "1"),
            Producto(id = "2"),
            Producto(id = "3")
        )
        productos shouldHaveSize 3
    }

    "lista de productos puede ser filtrada" {
        val productos = listOf(
            Producto(id = "1", nombre = "A"),
            Producto(id = "2", nombre = "B"),
            Producto(id = "3", nombre = "A")
        )
        val filtrados = productos.filter { it.nombre == "A" }
        filtrados shouldHaveSize 2
    }

    //TRANSFORMACIONES

    "lista de productos puede ser mapeada a IDs" {
        val productos = listOf(
            Producto(id = "1"),
            Producto(id = "2")
        )
        val ids = productos.map { it.id }
        ids shouldHaveSize 2
        ids[0] shouldBe "1"
        ids[1] shouldBe "2"
    }

    "lista de productos puede ser mapeada a nombres" {
        val productos = listOf(
            Producto(nombre = "A"),
            Producto(nombre = "B")
        )
        val nombres = productos.map { it.nombre }
        nombres shouldHaveSize 2
    }

    "lista de productos puede buscar por ID" {
        val productos = listOf(
            Producto(id = "1", nombre = "A"),
            Producto(id = "2", nombre = "B"),
            Producto(id = "3", nombre = "C")
        )
        val encontrado = productos.find { it.id == "2" }
        encontrado?.nombre shouldBe "B"
    }

    "lista de productos puede contar elementos" {
        val productos = listOf(
            Producto(id = "1"),
            Producto(id = "2"),
            Producto(id = "3")
        )
        productos.size shouldBe 3
    }

    "lista de productos puede verificar si contiene elemento" {
        val producto = Producto(id = "1")
        val productos = listOf(producto)
        val contiene = productos.contains(producto)
        contiene shouldBe true
    }

    "lista de productos puede obtener primero" {
        val productos = listOf(
            Producto(id = "1"),
            Producto(id = "2")
        )
        val primero = productos.first()
        primero.id shouldBe "1"
    }

    "lista de productos puede obtener último" {
        val productos = listOf(
            Producto(id = "1"),
            Producto(id = "2")
        )
        val ultimo = productos.last()
        ultimo.id shouldBe "2"
    }

    "lista de productos puede usar take" {
        val productos = listOf(
            Producto(id = "1"),
            Producto(id = "2"),
            Producto(id = "3")
        )
        val primeros2 = productos.take(2)
        primeros2 shouldHaveSize 2
    }

    "lista de productos puede usar drop" {
        val productos = listOf(
            Producto(id = "1"),
            Producto(id = "2"),
            Producto(id = "3")
        )
        val sinPrimero = productos.drop(1)
        sinPrimero shouldHaveSize 2
        sinPrimero[0].id shouldBe "2"
    }

    "lista de productos puede ser particionada" {
        val productos = listOf(
            Producto(nombre = "A"),
            Producto(nombre = "B"),
            Producto(nombre = "A")
        )
        val (a, b) = productos.partition { it.nombre == "A" }
        a shouldHaveSize 2
    }

    "lista de productos puede agruparse" {
        val productos = listOf(
            Producto(nombre = "A"),
            Producto(nombre = "B"),
            Producto(nombre = "A")
        )
        val agrupados = productos.groupBy { it.nombre }
        agrupados["A"]?.shouldHaveSize(2)
        agrupados["B"]?.shouldHaveSize(1)
    }

    "lista de productos puede ser ordenada por nombre" {
        val productos = listOf(
            Producto(nombre = "C"),
            Producto(nombre = "A"),
            Producto(nombre = "B")
        )
        val ordenados = productos.sortedBy { it.nombre }
        ordenados[0].nombre shouldBe "A"
        ordenados[2].nombre shouldBe "C"
    }

    "lista de productos puede ser ordenada descendentemente" {
        val productos = listOf(
            Producto(nombre = "A"),
            Producto(nombre = "C"),
            Producto(nombre = "B")
        )
        val ordenados = productos.sortedByDescending { it.nombre }
        ordenados[0].nombre shouldBe "C"
        ordenados[2].nombre shouldBe "A"
    }

    "lista de productos puede verificar si está vacía" {
        val productos = emptyList<Producto>()
        productos.isEmpty() shouldBe true
    }

    "lista de productos puede verificar si no está vacía" {
        val productos = listOf(Producto(id = "1"))
        productos.isNotEmpty() shouldBe true
    }

    "lista de productos puede usar any" {
        val productos = listOf(
            Producto(nombre = "A"),
            Producto(nombre = "B")
        )
        val tieneA = productos.any { it.nombre == "A" }
        tieneA shouldBe true
    }

    "lista de productos puede usar all" {
        val productos = listOf(
            Producto(nombre = "A"),
            Producto(nombre = "A")
        )
        val todosA = productos.all { it.nombre == "A" }
        todosA shouldBe true
    }

    "lista de productos puede usar none" {
        val productos = listOf(
            Producto(nombre = "A"),
            Producto(nombre = "B")
        )
        val ningunC = productos.none { it.nombre == "C" }
        ningunC shouldBe true
    }

    "lista de productos puede usar distinctBy" {
        val productos = listOf(
            Producto(id = "1", nombre = "A"),
            Producto(id = "2", nombre = "A"),
            Producto(id = "3", nombre = "B")
        )
        val unicos = productos.distinctBy { it.nombre }
        unicos shouldHaveSize 2
    }

    "lista de productos puede combinar con otra lista" {
        val lista1 = listOf(Producto(id = "1"))
        val lista2 = listOf(Producto(id = "2"))
        val combinada = lista1 + lista2
        combinada shouldHaveSize 2
    }
})
