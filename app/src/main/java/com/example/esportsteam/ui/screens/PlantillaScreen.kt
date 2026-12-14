package com.example.esportsteam.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.esportsteam.R
import com.example.esportsteam.model.Jugador
import com.example.esportsteam.ui.theme.MyApplicationTheme

/**
 * PANTALLA 1 – Plantilla del equipo.
 *
 * No conoce el ViewModel ni la navegación: recibe los datos (nombreEquipo, jugadores)
 * y comunica lo que pulsa el usuario mediante lambdas. Esto la hace reutilizable y
 * permite previsualizarla con datos falsos.
 */
@Composable
fun PlantillaScreen(
    nombreEquipo: String,
    jugadores: List<Jugador>,
    onAnadirJugador: () -> Unit,
    onModificarJugador: (Int) -> Unit,
    onEliminarJugador: (Int) -> Unit
) {
    // Jugador pendiente de confirmar borrado. Se guarda su id (un Int) para que
    // rememberSaveable pueda conservarlo si se gira el móvil con el diálogo abierto.
    var idAEliminar by rememberSaveable { mutableStateOf<Int?>(null) }

    Scaffold(
        floatingActionButton = {
            ExtendedFloatingActionButton(onClick = onAnadirJugador) {
                Text("Añadir jugador")
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Text(
                text = nombreEquipo,
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.headlineLarge,
                modifier = Modifier
                    .padding(top = 24.dp)
                    .align(Alignment.CenterHorizontally)
            )
            // Contador: se recalcula solo porque `jugadores` es una lista observable.
            Text(
                text = if (jugadores.size == 1) "1 integrante" else "${jugadores.size} integrantes",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier
                    .padding(top = 4.dp, bottom = 16.dp)
                    .align(Alignment.CenterHorizontally)
            )

            if (jugadores.isEmpty()) {
                // Estado vacío: invitar a crear el primer jugador.
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "La plantilla está vacía.\nPulsa «Añadir jugador» para crear el primero.",
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    // Margen inferior para que el FAB no tape la última tarjeta
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 88.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // key = id: Compose identifica cada tarjeta por su jugador y no por
                    // su posición, así al borrar uno no se "mezclan" estados entre filas.
                    items(jugadores, key = { it.id }) { jugador ->
                        TarjetaJugador(
                            jugador = jugador,
                            onModificar = { onModificarJugador(jugador.id) },
                            onEliminar = { idAEliminar = jugador.id }
                        )
                    }
                }
            }
        }
    }

    // Diálogo de confirmación de borrado (ya existía; se mantiene)
    val jugadorAEliminar = jugadores.firstOrNull { it.id == idAEliminar }
    if (jugadorAEliminar != null) {
        AlertDialog(
            onDismissRequest = { idAEliminar = null },
            title = { Text("Eliminar jugador") },
            text = { Text("¿Estás seguro de eliminar a ${jugadorAEliminar.nombre}?") },
            confirmButton = {
                TextButton(onClick = {
                    onEliminarJugador(jugadorAEliminar.id)
                    idAEliminar = null
                }) {
                    Text("Eliminar", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { idAEliminar = null }) { Text("Cancelar") }
            }
        )
    }
}

/** Tarjeta de un jugador (antes `mostrarJugador`). */
@Composable
private fun TarjetaJugador(
    jugador: Jugador,
    onModificar: () -> Unit,
    onEliminar: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = jugador.imagen),
                contentDescription = "Foto de ${jugador.nombre}",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(72.dp)
                    .clip(CircleShape)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = jugador.nombre,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(text = "Rol: ${jugador.rol}", style = MaterialTheme.typography.bodyMedium)
                Text(text = "Nickname: ${jugador.nickname}", style = MaterialTheme.typography.bodySmall)
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = onModificar) { Text("Modificar") }
                    OutlinedButton(onClick = onEliminar) {
                        Text("Eliminar", color = MaterialTheme.colorScheme.error)
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PlantillaScreenPreview() {
    MyApplicationTheme {
        PlantillaScreen(
            nombreEquipo = "TEAM TITANS",
            jugadores = listOf(
                Jugador(1, "xPeke", "xPeke", "mid", R.drawable.xpeke),
                Jugador(2, "Rodolfo Andes", "Epoxie", "jungle", R.drawable.jugador2)
            ),
            onAnadirJugador = {},
            onModificarJugador = {},
            onEliminarJugador = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PlantillaVaciaPreview() {
    MyApplicationTheme {
        PlantillaScreen("TEAM TITANS", emptyList(), {}, {}, {})
    }
}
