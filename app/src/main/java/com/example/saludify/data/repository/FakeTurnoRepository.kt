
package com.example.saludify.data.repository

import com.example.saludify.domain.model.Turno
import com.example.saludify.domain.repository.TurnoRepository

class FakeTurnoRepository : TurnoRepository {

    override fun getProximoTurno(): Turno {

        return Turno(
            id = 1,
            especialidad = "Cardiología",
            fecha = "25/06/2026",
            hora = "15:00"
        )
    }
}