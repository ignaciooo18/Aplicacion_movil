package com.example.baseproject.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.baseproject.data.VeterinaryRepository
import com.example.baseproject.model.Veterinario
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class VeterinarioViewModel : ViewModel() {

    // Instancia del repositorio que creamos antes
    private val repository = VeterinaryRepository()

    // Estado que observará la pantalla (comienza con lista vacía)
    private val _veterinarios = MutableStateFlow<List<Veterinario>>(emptyList())
    val veterinarios: StateFlow<List<Veterinario>> = _veterinarios

    init {
        // Apenas se crea el ViewModel, vamos a buscar los datos
        cargarVeterinarios()
    }

    private fun cargarVeterinarios() {
        viewModelScope.launch {
            // Llamamos a la función del repositorio (Repository)
            val lista = repository.getVeterinarios()
            _veterinarios.value = lista
        }
    }
}