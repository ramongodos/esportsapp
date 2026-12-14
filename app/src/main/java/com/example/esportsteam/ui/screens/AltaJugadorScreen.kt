package com.example.esportsteam.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.esportsteam.model.Jugador
import com.example.esportsteam.ui.theme.MyApplicationTheme

/**
 * PANTALLA 2 – Alta (o modificación) de jugador.
 *
 * - Si `jugadorAEditar` es null, el formulario se abre vcío para hacer el alta.
 * - Los datos escritos viven solo en esta pantalla. Si el usuario cancela o pulsa
 *   Atrás, la entrada se saca de la pila y su estado se descarta: la plantilla no cambia.
 * - Solo llama a `onGuardar` cuando los tres campos son válidos; si no, marca en rojo
 *   el campo que falta y el formulario sigue abierto.
 */
@Composable
fun AltaJugadorScreen(
    jugadorAEditar: Jugador?,
    onGuardar: (nombre: String, nickname: String, rol: String) -> Unit,
    onCancelar: () -> Unit
) {
    // rememberSaveable: lo escrito sobrevive a un giro de pantalla mientras el
    // formulario está abierto.
    var nombre by rememberSaveable { mutableStateOf(jugadorAEditar?.nombre ?: "") }
    var rol by rememberSaveable { mutableStateOf(jugadorAEditar?.rol ?: "") }
    var nickname by rememberSaveable { mutableStateOf(jugadorAEditar?.nickname ?: "") }

    // Los errores solo se muestran después de pulsar Guardar al menos una vez,
    // para no pintar en rojo nada más abrir el formulario.
    var intentoGuardar by rememberSaveable { mutableStateOf(false) }

    val errorNombre = intentoGuardar && nombre.isBlank()
    val errorRol = intentoGuardar && rol.isBlank()
    val errorNickname = intentoGuardar && nickname.isBlank()

    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .imePadding()
                .verticalScroll(rememberScrollState()) // para que quepa en horizontal
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = if (jugadorAEditar == null) "Alta de jugador" else "Modificar jugador",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )

            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre *") },
                singleLine = true,
                isError = errorNombre,
                supportingText = { if (errorNombre) Text("El nombre es obligatorio") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = rol,
                onValueChange = { rol = it },
                label = { Text("Rol *") },
                singleLine = true,
                isError = errorRol,
                supportingText = { if (errorRol) Text("El rol es obligatorio") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = nickname,
                onValueChange = { nickname = it },
                label = { Text("Nickname *") },
                singleLine = true,
                isError = errorNickname,
                supportingText = { if (errorNickname) Text("El nickname es obligatorio") },
                modifier = Modifier.fillMaxWidth()
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.End)
            ) {
                OutlinedButton(onClick = onCancelar) { Text("Cancelar") }
                Button(onClick = {
                    intentoGuardar = true

                    if (nombre.isNotBlank() && rol.isNotBlank() && nickname.isNotBlank()) {
                        onGuardar(nombre, nickname, rol)
                    }
                }) {
                    Text("Guardar")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AltaJugadorScreenPreview() {
    MyApplicationTheme {
        AltaJugadorScreen(jugadorAEditar = null, onGuardar = { _, _, _ -> }, onCancelar = {})
    }
}
