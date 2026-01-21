package ru.vchernysheva.thousandscourses.model

import androidx.annotation.StringRes

sealed class ValidationResult {
    data object Valid : ValidationResult()
    data class Invalid(@param:StringRes val messageRes: Int) : ValidationResult()
}