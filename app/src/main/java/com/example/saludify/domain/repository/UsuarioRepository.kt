package com.example.saludify.domain.repository

import com.example.saludify.domain.model.Usuario

interface UsuarioRepository {

    fun getUsuario(): Usuario

}
