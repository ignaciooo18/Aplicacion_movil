package com.example.baseproject.ui.viewmodel

import com.example.baseproject.data.VeterinaryRepository
import com.example.baseproject.model.Veterinario
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.test.*
import org.junit.jupiter.api.*

class VeterinaryViewModelTest {

    private val dispatcher = StandardTestDispatcher()
    private lateinit var repository: VeterinaryRepository
    private lateinit var viewModel: VeterinarioViewModel

    @BeforeEach
    fun setup() {
        Dispatchers.setMain(dispatcher)
        repository = mockk()
    }

    @AfterEach
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `cargarVeterinarios carga lista correctamente`() = runTest {
        val fakeList = listOf(Veterinario("1", "Vet A", "Direccion"))

        coEvery { repository.getVeterinarios() } returns fakeList

        viewModel = VeterinarioViewModel(repository)

        advanceUntilIdle()

        Assertions.assertEquals(1, viewModel.veterinarios.value.size)
        Assertions.assertEquals("Vet A", viewModel.veterinarios.value[0].nombre)
    }

    @Test
    fun `cargarVeterinarios retorna vacio si falla`() = runTest {

        coEvery { repository.getVeterinarios() } throws Exception("Error Firestore")

        viewModel = VeterinarioViewModel(repository)

        advanceUntilIdle()

        Assertions.assertEquals(0, viewModel.veterinarios.value.size)
    }
}
