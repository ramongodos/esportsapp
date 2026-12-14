package com.example.esportsteam.model

import androidx.annotation.DrawableRes

/**
 * Modelo de un jugador del equipo.
 *
 * El id ya no se genera aquí porque ahora  lo asigna el ViewModel,
 * que es quien gestiona la lista.
 */
data class Jugador(
    val id: Int,
    val nombre: String,
    val nickname: String,
    val rol: String,
    @DrawableRes val imagen: Int
)
