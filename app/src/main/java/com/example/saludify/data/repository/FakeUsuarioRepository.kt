package com.example.saludify.data.repository

import com.example.saludify.data.session.SessionManager
import com.example.saludify.domain.model.Usuario
import com.example.saludify.domain.repository.UsuarioRepository

class FakeUsuarioRepository : UsuarioRepository {

    private val usuarios = listOf(

        Usuario(
            id = 1,
            nombre = "Leonardo",
            apellido = "Saavedra",
            dni = "12345678",
            email = "leonardo@email.com",
            password = "1234"
        ),

        Usuario(
            id = 2,
            nombre = "Juan",
            apellido = "Perez",
            dni = "87654321",
            email = "juan@email.com",
            password = "abcd"
        )
    )

    override fun getUsuario(): Usuario {
        return usuarios.first()
    }

    fun autenticar(
        dni: String,
        password: String
    ): Usuario? {

        val usuario = usuarios.find {

            it.dni == dni &&
                    it.password == password

        }

        SessionManager.usuarioActual = usuario

        return usuario
    }

    fun getUsuarioLogueado(): Usuario? {

        return SessionManager.usuarioActual

    }
}

