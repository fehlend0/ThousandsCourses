package ru.vchernysheva.thousandscourses.domain.auth.usecase

import ru.vchernysheva.thousandscourses.domain.auth.preferences.AppPreferences
import javax.inject.Inject

class IsOnboardingCompletedUseCase @Inject constructor(
    private val prefs: AppPreferences
) {
    operator fun invoke(): Boolean = prefs.isOnboardingCompleted()
}
