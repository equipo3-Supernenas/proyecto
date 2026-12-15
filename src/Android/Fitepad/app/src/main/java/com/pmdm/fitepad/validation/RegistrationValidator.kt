package com.pmdm.fitepad.validation

private const val MIN_PASSWORD_LENGTH = 8

private val emailPattern = Regex(
    """^[A-Za-z0-9!#$%&'*+/=?^_`{|}~-]+(?:\.[A-Za-z0-9!#$%&'*+/=?^_`{|}~-]+)*@(?:[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?\.)+[A-Za-z]{2,63}$"""
)

data class RegistrationValidationResult(
    val nameError: String? = null,
    val emailError: String? = null,
    val passwordError: String? = null,
) {
    val isValid: Boolean
        get() = nameError == null && emailError == null && passwordError == null
}

object RegistrationValidator {
    fun validate(name: String, email: String, password: String): RegistrationValidationResult {
        return RegistrationValidationResult(
            nameError = if (name.isBlank()) "El nombre es obligatorio." else null,
            emailError = if (!emailPattern.matches(email)) {
                "Introduce un correo electrónico válido."
            } else {
                null
            },
            passwordError = if (password.length < MIN_PASSWORD_LENGTH) {
                "La contraseña debe tener al menos 8 caracteres."
            } else {
                null
            },
        )
    }
}
