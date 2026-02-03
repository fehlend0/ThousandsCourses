package ru.vchernysheva.thousandscourses.root

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import ru.vchernysheva.thousandscourses.domain.auth.preferences.AppPreferences
import javax.inject.Inject

@HiltViewModel
class RootViewModel @Inject constructor(
    private val appPreferences: AppPreferences
) : ViewModel() {

    val onboardingCompleted: Boolean =
        appPreferences.isOnboardingCompleted()
}