package com.example.esportsteam

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

/** Pruebas de la lógica del EquipoViewModel (se ejecutan en el PC, sin emulador). */
class EquipoViewModelTest {

    @Test
    fun guardarDosJugadores_elContadorAumentaEnDos() {
        val vm = EquipoViewModel()
        val antes = vm.jugadores.size
        vm.anadirJugador("Ana", "Anix", "mid")
        vm.anadirJugador("Luis", "Lu", "support")
        assertEquals(antes + 2, vm.jugadores.size)
        assertEquals("Anix", vm.jugadores[vm.jugadores.size - 2].nickname)
        assertEquals("Lu", vm.jugadores.last().nickname)
    }

    @Test
    fun eliminarJugador_elContadorDisminuye() {
        val vm = EquipoViewModel()
        val antes = vm.jugadores.size
        val id = vm.jugadores.first().id
        vm.eliminarJugador(id)
        assertEquals(antes - 1, vm.jugadores.size)
        assertNull(vm.buscarJugador(id))
    }

    @Test
    fun modificarJugador_conservaIdYPosicion() {
        val vm = EquipoViewModel()
        val original = vm.jugadores[1]
        vm.modificarJugador(original.id, "Nuevo", "Nick", "top")
        val modificado = vm.jugadores[1]
        assertEquals(original.id, modificado.id)
        assertEquals("Nuevo", modificado.nombre)
    }
}
