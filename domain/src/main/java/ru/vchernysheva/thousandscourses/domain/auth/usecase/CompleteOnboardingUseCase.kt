package ru.vchernysheva.thousandscourses.domain.auth.usecase

import ru.vchernysheva.thousandscourses.domain.auth.preferences.AppPreferences
import javax.inject.Inject

class CompleteOnboardingUseCase @Inject constructor(
    private val prefs: AppPreferences
) {
    operator fun invoke() = prefs.setOnboardingCompleted(true)
}