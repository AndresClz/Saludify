package com.example.saludify.data.repository

import com.example.saludify.domain.model.Especialidad
import com.example.saludify.domain.repository.EspecialidadRepository

class FakeEspecialidadRepository : EspecialidadRepository {

    override fun getEspecialidades(): List<Especialidad> {

        return listOf(

            Especialidad(
                id = 1,
                nombre = "Cardiología"
            ),

            Especialidad(
                id = 2,
                nombre = "Clínica Médica"
            ),

            Especialidad(
                id = 3,
                nombre = "Dermatología"
            ),

            Especialidad(
                id = 4,
                nombre = "Traumatología"
            ),

            Especialidad(
                id = 5,
                nombre = "Pediatría"
            )
        )
    }
}