package com.example.saludify.domain.usecase

import com.example.saludify.domain.model.Turno
import com.example.saludify.domain.repository.TurnoRepository

class GetProximoTurnoUseCase(
    private val repository: TurnoRepository
) {

    operator fun invoke(): Turno {

        return repository.getProximoTurno()

    }
}