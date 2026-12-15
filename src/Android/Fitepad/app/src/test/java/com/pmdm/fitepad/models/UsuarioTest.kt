package com.pmdm.fitepad.models

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class UsuarioTest {
    @Test
    fun registrationCanCreateUserWithoutProfileDetails() {
        val usuario = Usuario(
            id = 1,
            nombre = "Alex",
            email = "alex@example.com",
        )

        assertEquals(1, usuario.id)
        assertEquals("Alex", usuario.nombre)
        assertEquals("alex@example.com", usuario.email)
        assertNull(usuario.telefono)
        assertNull(usuario.edad)
        assertNull(usuario.altura)
        assertNull(usuario.peso)
    }

    @Test
    fun profileDetailsCanBeProvidedWhenAvailable() {
        val usuario = Usuario(
            id = 1,
            nombre = "Alex",
            email = "alex@example.com",
            telefono = 123456789,
            edad = 25,
            altura = 1.75f,
            peso = 70f,
        )

        assertEquals(123456789, usuario.telefono)
        assertEquals(25, usuario.edad)
        assertEquals(1.75f, usuario.altura)
        assertEquals(70f, usuario.peso)
    }
}
