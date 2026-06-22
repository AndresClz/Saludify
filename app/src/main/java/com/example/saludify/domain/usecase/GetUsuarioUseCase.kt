package com.example.saludify.domain.usecase

import com.example.saludify.domain.model.Usuario
import com.example.saludify.domain.repository.UsuarioRepository

class GetUsuarioUseCase(
    private val repository: UsuarioRepository
) {

    operator fun invoke(): Usuario {

        return repository.getUsuario()

    }
}