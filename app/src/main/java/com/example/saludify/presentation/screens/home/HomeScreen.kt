

package com.example.saludify.presentation.screens.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.saludify.presentation.components.BottomBar
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.saludify.presentation.viewmodel.HomeViewModel

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = viewModel()
) {

    val usuario = viewModel.usuario.collectAsStateWithLifecycle()

    val turno = viewModel.proximoTurno.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Bienvenido ${usuario.value.nombre}",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text("Credencial Digital")

                "Afiliado: ${usuario.value.nombre} ${usuario.value.apellido}"

                Text("DNI: ${usuario.value.dni}")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { }
        ) {
            Text("Ver Token")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text("Próximo Turno")

                Text(turno.value.especialidad)

                Text(
                    "${turno.value.fecha} - ${turno.value.hora}"
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text("Accesos rápidos")

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = { }
        ) {
            Text("Sacar Turno")
        }

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = { }
        ) {
            Text("Cartilla Médica")
        }

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = { }
        ) {
            Text("Reintegros")
        }
    }
}