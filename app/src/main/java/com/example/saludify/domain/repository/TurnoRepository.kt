package com.example.saludify.domain.repository

import com.example.saludify.domain.model.Turno

interface TurnoRepository {

    fun getProximoTurno(): Turno

}