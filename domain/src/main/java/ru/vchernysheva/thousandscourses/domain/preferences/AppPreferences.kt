package ru.vchernysheva.thousandscourses.domain.preferences

interface AppPreferences {
    fun setOnboardingCompleted(completed: Boolean)
    fun isOnboardingCompleted(): Boolean
}