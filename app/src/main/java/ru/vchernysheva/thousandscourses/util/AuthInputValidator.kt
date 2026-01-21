package ru.vchernysheva.thousandscourses.util

import ru.vchernysheva.thousandscourses.R
import ru.vchernysheva.thousandscourses.model.ValidationResult
import javax.inject.Inject

class AuthInputValidator @Inject constructor() {
    private val cyrillicRegex = Regex("[\\u0400-\\u04FF\\u0500-\\u052F]")

    private val emailRegex = Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")

    fun removeCyrillicLetters(input: String): String {
        return input.replace(cyrillicRegex, "")
    }

    fun validateEmail(email: String): ValidationResult {
        if (email.isBlank()) return ValidationResult.Invalid(R.string.error_email_empty)
        if (cyrillicRegex.containsMatchIn(email)) return ValidationResult.Invalid(R.string.error_email_cyrillic_not_allowed)
        if (!emailRegex.matches(email)) return ValidationResult.Invalid(R.string.error_email_invalid_format)
        return ValidationResult.Valid
    }

    fun validatePassword(password: String): ValidationResult {
        if (password.isBlank()) return ValidationResult.Invalid(R.string.error_password_empty)
        return ValidationResult.Valid
    }
}