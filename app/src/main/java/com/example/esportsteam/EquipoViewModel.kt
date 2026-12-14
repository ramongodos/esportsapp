package com.example.esportsteam

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.esportsteam.model.Jugador

/**
 * ViewModel  compartido por las dos pantallas.
 *
 * - Guarda la lista observable de jugadores (mutableStateListOf): cualquier cambio
 *   (añadir, eliminar, modificar) recompone automáticamente la UI que la lee.
 *
 * - Las pantallas NO acceden al ViewModel: reciben los datos y las acciones como
 *   parámetros/lambdas desde MainActivity.
 */
class EquipoViewModel : ViewModel() {

    val nombreEquipo = "TEAM TITANS"

    private var siguienteId = 1

    // Lista mutable privada: solo el ViewModel puede modificarla.
    private val _jugadores = mutableStateListOf<Jugador>()

    // Vista de solo lectura para la UI.
    val jugadores: List<Jugador> get() = _jugadores

    init {
        anadirJugador("xPeke", "xPeke", "mid", R.drawable.xpeke)
        anadirJugador("Rodolfo Andes", "Epoxie", "jungle", R.drawable.jugador2)
        anadirJugador("Umberto Frigodedo", "Sancho", "support", R.drawable.jugador3)
        anadirJugador("Eustaquio Habichuela", "TakiTaki", "damage carry", R.drawable.jugador4)
        anadirJugador("Federico Picapiedra", "Pedro Stone", "suplente", R.drawable.jugador)
    }

    fun anadirJugador(
        nombre: String,
        nickname: String,
        rol: String,
        imagen: Int = R.drawable.jugador
    ) {
        _jugadores.add(
            Jugador(
                id = siguienteId++,
                nombre = nombre.trim(),
                nickname = nickname.trim(),
                rol = rol.trim(),
                imagen = imagen
            )
        )
    }

    fun modificarJugador(id: Int, nombre: String, nickname: String, rol: String) {
        val index = _jugadores.indexOfFirst { it.id == id }
        if (index != -1) {
            // Se conserva id e imagen; solo cambian los datos del formulario.
            _jugadores[index] = _jugadores[index].copy(
                nombre = nombre.trim(),
                nickname = nickname.trim(),
                rol = rol.trim()
            )
        }
    }

    fun eliminarJugador(id: Int) {
        _jugadores.removeAll { it.id == id }
    }

    fun buscarJugador(id: Int): Jugador? = _jugadores.firstOrNull { it.id == id }
}
