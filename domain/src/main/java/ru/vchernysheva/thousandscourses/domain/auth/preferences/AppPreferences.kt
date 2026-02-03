package ru.vchernysheva.thousandscourses.domain.auth.preferences

interface AppPreferences {
    fun setOnboardingCompleted(completed: Boolean)
    fun isOnboardingCompleted(): Boolean
}