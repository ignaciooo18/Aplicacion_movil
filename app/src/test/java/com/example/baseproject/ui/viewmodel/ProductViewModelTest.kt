package com.example.baseproject.ui.viewmodel

import app.cash.turbine.test
import com.example.baseproject.data.ProductRepository
import com.example.baseproject.model.Producto
import com.example.baseproject.model.StorePrice
import io.kotest.matchers.collections.shouldBeEmpty
import io.kotest.matchers.shouldBe
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.*
import org.junit.jupiter.api.*
import org.junit.jupiter.api.Assertions.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
class ProductViewModelTest {

    private val dispatcher = StandardTestDispatcher()

    private lateinit var repository: ProductRepository
    private lateinit var viewModel: ProductViewModel

    @BeforeEach
    fun setup() {
        Dispatchers.setMain(dispatcher)
        repository = mockk(relaxed = true)
    }

    @AfterEach
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `cuando el ViewModel se crea, los productos se cargan correctamente`() = runTest(dispatcher) {
        val productos = listOf(
            Producto(
                id = "1",
                nombre = "Prod A",
                precios = listOf(StorePrice(nombreTienda = "Tienda 1", precio = "10.0"))
            ),
            Producto(
                id = "2",
                nombre = "Prod B",
                precios = listOf(StorePrice(nombreTienda = "Tienda 2", precio = "20.0"))
            )
        )
        coEvery { repository.getProductos() } returns productos

        viewModel = ProductViewModel(repository)
        advanceUntilIdle()

        assertEquals(2, viewModel.productos.value.size)
        assertEquals("Prod A", viewModel.productos.value[0].nombre)
        // Verificamos también el precio anidado
        assertEquals("10.0", viewModel.productos.value[0].precios.first().precio)

        coVerify(exactly = 1) { repository.getProductos() }
    }

    @Test
    fun `cuando el repositorio falla, la lista de productos debe estar vacía`() = runTest(dispatcher) {
        coEvery { repository.getProductos() } throws Exception("Error de red simulado")
        viewModel = ProductViewModel(repository)
        advanceUntilIdle()
        viewModel.productos.value.shouldBeEmpty()
    }

    @Test
    fun `cuando el repositorio devuelve una lista vacía, el ViewModel la refleja`() = runTest(dispatcher) {
        coEvery { repository.getProductos() } returns emptyList()
        viewModel = ProductViewModel(repository)
        advanceUntilIdle()
        viewModel.productos.value.shouldBeEmpty()
    }

    @Test
    fun `el StateFlow emite el estado inicial vacío y luego la lista de productos`() = runTest(dispatcher) {
        val productos = listOf(
            Producto(
                id = "3",
                nombre = "Producto Turbine",
                precios = listOf(StorePrice(precio = "30.0"))
            )
        )
        coEvery { repository.getProductos() } returns productos

        viewModel = ProductViewModel(repository)

        viewModel.productos.test {
            awaitItem() shouldBe emptyList()

            val segundaEmision = awaitItem()
            segundaEmision.size shouldBe 1
            segundaEmision.first().nombre shouldBe "Producto Turbine"

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `si el ViewModel se crea varias veces, cada instancia carga sus propios datos`() = runTest(dispatcher) {
        val productosVM1 = listOf(Producto(id = "1", nombre = "Producto VM1", precios = listOf(StorePrice(precio = "1.0"))))
        val productosVM2 = listOf(Producto(id = "2", nombre = "Producto VM2", precios = listOf(StorePrice(precio = "2.0"))))

        coEvery { repository.getProductos() } returns productosVM1
        val viewModel1 = ProductViewModel(repository)
        advanceUntilIdle()
        viewModel1.productos.value.first().nombre shouldBe "Producto VM1"

        coEvery { repository.getProductos() } returns productosVM2
        val viewModel2 = ProductViewModel(repository)
        advanceUntilIdle()
        viewModel2.productos.value.first().nombre shouldBe "Producto VM2"

        viewModel1.productos.value.first().nombre shouldBe "Producto VM1"
        coVerify(exactly = 2) { repository.getProductos() }
    }
}
