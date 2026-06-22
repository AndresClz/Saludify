package com.example.saludify.domain.repository

import com.example.saludify.domain.model.Especialidad

interface EspecialidadRepository {

    fun getEspecialidades(): List<Especialidad>

}