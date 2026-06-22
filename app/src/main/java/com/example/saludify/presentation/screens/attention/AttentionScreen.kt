package com.example.saludify.presentation.screens.attention

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text

import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

import com.example.saludify.presentation.viewmodel.AttentionViewModel
@Composable
fun AttentionScreen(
    viewModel: AttentionViewModel = viewModel()
) {

    val especialidades =
        viewModel.especialidades
            .collectAsStateWithLifecycle()

    LazyColumn {

        items(
            especialidades.value
        ) { especialidad ->

            Card {

                Text(
                    text = especialidad.nombre
                )

            }
        }
    }
}