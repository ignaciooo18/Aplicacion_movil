package com.example.baseproject.ui.screens.products

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.lifecycle.ViewModel
import com.example.baseproject.model.Producto
import com.example.baseproject.ui.viewmodel.ProductViewModel
import org.junit.Rule
import org.junit.Test
import io.mockk.mockk
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ProductsScreenTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun muestraListaDeProductos() {

        val productos = listOf(
            Producto("1", "Collar", "desc", emptyList()),
            Producto("2", "Comida", "desc", emptyList())
        )

        val fakeVm = object : ProductViewModel(mockk()) {
            init { _productos.value = productos }
        }

        composeRule.setContent {
            ProductsScreen(
                onProductClick = {},
                onBackClick = {},
                viewModel = fakeVm
            )
        }

        composeRule.onNodeWithText("Collar").assertExists()
        composeRule.onNodeWithText("Comida").assertExists()
    }
    class FakeProductViewModel(
        productosIniciales: List<Producto>
    ) : ViewModel() {

        private val _productos = MutableStateFlow(productosIniciales)
        val productos: StateFlow<List<Producto>> = _productos.asStateFlow()
}
}
