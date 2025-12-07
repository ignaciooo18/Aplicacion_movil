package com.example.baseproject.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.baseproject.data.VeterinaryRepository
import com.example.baseproject.model.Veterinario
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

open class VeterinarioViewModel(
    private val repository: VeterinaryRepository
) : ViewModel() {

    private val _veterinarios = MutableStateFlow<List<Veterinario>>(emptyList())
    open val veterinarios: StateFlow<List<Veterinario>> = _veterinarios

    init {
        cargarVeterinarios()
    }

    internal open fun cargarVeterinarios() {
        viewModelScope.launch {
            try {
                val lista = repository.getVeterinarios()
                _veterinarios.value = lista
            } catch (e: Exception) {
                _veterinarios.value = emptyList()
            }
        }
    }
}
