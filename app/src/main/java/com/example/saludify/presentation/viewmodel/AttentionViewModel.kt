package com.example.saludify.presentation.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

import com.example.saludify.domain.model.Especialidad
import com.example.saludify.data.repository.FakeEspecialidadRepository

class AttentionViewModel : ViewModel() {

    private val repository = FakeEspecialidadRepository()

    private val _especialidades =
        MutableStateFlow(
            repository.getEspecialidades()
        )

    val especialidades: StateFlow<List<Especialidad>>
            = _especialidades
}