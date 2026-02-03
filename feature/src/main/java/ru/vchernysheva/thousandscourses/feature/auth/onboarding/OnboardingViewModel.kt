package ru.vchernysheva.thousandscourses.feature.auth.onboarding

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import ru.vchernysheva.thousandscourses.domain.auth.usecase.CompleteOnboardingUseCase
import ru.vchernysheva.thousandscourses.domain.auth.usecase.IsOnboardingCompletedUseCase
import javax.inject.Inject

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    isCompleted: IsOnboardingCompletedUseCase,
    private val completeOnboarding: CompleteOnboardingUseCase
) : ViewModel() {
    private var _onboardingCompleted = MutableStateFlow(isCompleted())
    val onboardingCompleted = _onboardingCompleted.asStateFlow()

    fun onContinueButtonClicked() {
        completeOnboarding()
        _onboardingCompleted.value = true
    }
}