package ru.vchernysheva.thousandscourses.view.root.onboarding

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import ru.vchernysheva.thousandscourses.storage.AppPreferences
import javax.inject.Inject

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val appPreferences: AppPreferences
) : ViewModel() {
    private var _onboardingCompleted = MutableStateFlow(appPreferences.isOnboardingCompleted())
    val onboardingCompleted = _onboardingCompleted.asStateFlow()

    fun onContinueButtonClicked() {
        appPreferences.setOnboardingCompleted(completed = true)
        _onboardingCompleted.value = true
    }
}