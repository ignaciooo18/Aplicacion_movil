package com.example.baseproject.ui.screens.veterinarios

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import com.example.baseproject.model.Veterinario
import com.example.baseproject.ui.screens.veterinarios.VeterinarioScreen
import com.example.baseproject.ui.viewmodel.VeterinarioViewModel
import io.mockk.mockk
import kotlinx.coroutines.flow.MutableStateFlow
import org.junit.Rule
import org.junit.Test

class VeterinariosScreenTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun muestraListaDeVeterinarios() {
        val vets = listOf(
            Veterinario("1", "Juan", "Perros"),
            Veterinario("2", "Ana", "Gatos")
        )

        composeRule.setContent {
            VeterinarioScreen(
                onBackClick = {},
                onVetClick = {},
                viewModel = FakeVetViewModel(vets)
            )
        }
        class FakeVetVM(lista: List<Veterinario>) : VeterinarioViewModel(mockk(relaxed = true)) {
            override val veterinarios = MutableStateFlow(lista)
        }


        composeRule.onNodeWithText("Juan").assertExists()
        composeRule.onNodeWithText("Ana").assertExists()
    }
    class FakeVetViewModel(lista: List<Veterinario>) :
        VeterinarioViewModel(mockk(relaxed = true)) {

        override val veterinarios = MutableStateFlow(lista)

        // Evitamos que se ejecute cargarVeterinarios() del init original
        override fun cargarVeterinarios() {}
    }

}
