package com.example.esportsteam.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

/*
 * Destinos de navegación (Navigation 3).
 *
 * En Navigation 3 la pila es una lista de claves NavKey que controlamos nosotros.
 * Son @Serializable para que rememberNavBackStack pueda guardar la pila y restaurarla
 * al girar el móvil o si el sistema mata la Activity.
 */

/** Pantalla 1: plantilla del equipo. */
@Serializable
data object Plantilla : NavKey

/**
 * Pantalla 2: formulario de jugador.
 * - idJugador == null  -> alta de un jugador nuevo (campos vacíos).
 * - idJugador != null  -> edición de un jugador existente (se reutiliza el mismo formulario).
 */
@Serializable
data class FormularioJugador(val idJugador: Int? = null) : NavKey
