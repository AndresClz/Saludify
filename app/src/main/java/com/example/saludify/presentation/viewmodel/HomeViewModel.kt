package com.example.saludify.presentation.viewmodel

import androidx.lifecycle.ViewModel

import com.example.saludify.data.repository.FakeTurnoRepository
import com.example.saludify.data.repository.FakeUsuarioRepository
import com.example.saludify.data.session.SessionManager

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

import com.example.saludify.domain.model.Turno
import com.example.saludify.domain.model.Usuario

class HomeViewModel : ViewModel() {

    private val repository = FakeUsuarioRepository()

    private val turnoRepository = FakeTurnoRepository()

    private val _usuario =
        MutableStateFlow(
            SessionManager.usuarioActual
                ?: repository.getUsuario()
        )

    val usuario: StateFlow<Usuario> = _usuario

    private val _proximoTurno =
        MutableStateFlow(
            turnoRepository.getProximoTurno()
        )

    val proximoTurno: StateFlow<Turno> = _proximoTurno
}