package com.pmdm.fitepad.validation

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class RegistrationValidatorTest {
    @Test
    fun acceptsValidRegistration() {
        val result = RegistrationValidator.validate(
            name = "Alex",
            email = "alex+fit@example.co.uk",
            password = "12345678",
        )

        assertTrue(result.isValid)
        assertNull(result.nameError)
        assertNull(result.emailError)
        assertNull(result.passwordError)
    }

    @Test
    fun rejectsBlankName() {
        val result = RegistrationValidator.validate(
            name = " \t ",
            email = "alex@example.com",
            password = "12345678",
        )

        assertFalse(result.isValid)
        assertEquals("El nombre es obligatorio.", result.nameError)
    }

    @Test
    fun rejectsMalformedEmailAddresses() {
        val invalidEmails = listOf(
            "alex",
            "alex@example",
            "alex..smith@example.com",
            "alex@-example.com",
        )

        invalidEmails.forEach { email ->
            val result = RegistrationValidator.validate(
                name = "Alex",
                email = email,
                password = "12345678",
            )

            assertEquals(email, "Introduce un correo electrónico válido.", result.emailError)
        }
    }

    @Test
    fun passwordMustHaveAtLeastEightCharacters() {
        val tooShort = RegistrationValidator.validate(
            name = "Alex",
            email = "alex@example.com",
            password = "1234567",
        )
        val minimumLength = RegistrationValidator.validate(
            name = "Alex",
            email = "alex@example.com",
            password = "12345678",
        )

        assertFalse(tooShort.isValid)
        assertEquals("La contraseña debe tener al menos 8 caracteres.", tooShort.passwordError)
        assertTrue(minimumLength.isValid)
    }

    @Test
    fun reportsEveryInvalidFieldTogether() {
        val result = RegistrationValidator.validate(
            name = "",
            email = "not-an-email",
            password = "short",
        )

        assertFalse(result.isValid)
        assertEquals("El nombre es obligatorio.", result.nameError)
        assertEquals("Introduce un correo electrónico válido.", result.emailError)
        assertEquals("La contraseña debe tener al menos 8 caracteres.", result.passwordError)
    }
}
