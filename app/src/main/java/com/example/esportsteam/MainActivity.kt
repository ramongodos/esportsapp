package com.example.esportsteam

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.example.esportsteam.navigation.FormularioJugador
import com.example.esportsteam.navigation.Plantilla
import com.example.esportsteam.ui.screens.AltaJugadorScreen
import com.example.esportsteam.ui.screens.PlantillaScreen
import com.example.esportsteam.ui.theme.MyApplicationTheme

/** Única Activity de la app: solo monta el tema y la navegación. */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                EsportsApp()
            }
        }
    }
}

@Composable
fun EsportsApp(

    equipoViewModel: EquipoViewModel = viewModel()
) {
    val backStack = rememberNavBackStack(Plantilla)

    NavDisplay(
        backStack = backStack,

        onBack = { backStack.volver() },
        entryDecorators = listOf(rememberSaveableStateHolderNavEntryDecorator()),
        entryProvider = entryProvider {

            entry<Plantilla> {
                PlantillaScreen(
                    nombreEquipo = equipoViewModel.nombreEquipo,
                    jugadores = equipoViewModel.jugadores,
                    onAnadirJugador = { backStack.add(FormularioJugador()) },
                    onModificarJugador = { id -> backStack.add(FormularioJugador(id)) },
                    onEliminarJugador = { id -> equipoViewModel.eliminarJugador(id) }
                )
            }

            entry<FormularioJugador> { ruta ->
                val jugadorAEditar = ruta.idJugador?.let { equipoViewModel.buscarJugador(it) }
                AltaJugadorScreen(
                    jugadorAEditar = jugadorAEditar,
                    onGuardar = { nombre, nickname, rol ->
                        // Solo se guarda si el formulario sigue arriba de la pila: evita
                        // añadir el jugador dos veces si se pulsa guuardar muy rápido
                        // mientras se anima la vuelta.
                        if (backStack.lastOrNull() == ruta) {
                            if (jugadorAEditar == null) {
                                equipoViewModel.anadirJugador(nombre, nickname, rol)
                            } else {
                                equipoViewModel.modificarJugador(jugadorAEditar.id, nombre, nickname, rol)
                            }
                            // quitamos el formulario de la pila
                            backStack.volver()
                        }
                    },
                    // Cancelar = lo mismo que Atrás, descartamos lo escrito.
                    onCancelar = { backStack.volver() }
                )
            }
        }
    )
}

/**
 * Vuelve a la pantalla anterior retirando el destino actual de la pila.
 * Nunca deja la pila vacía (NavDisplay necesita al menos una entrada).
 */
private fun NavBackStack<NavKey>.volver() {
    if (size > 1) removeAt(lastIndex)
}
