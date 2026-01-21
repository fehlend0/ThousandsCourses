package ru.vchernysheva.thousandscourses.view.root

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import ru.vchernysheva.thousandscourses.storage.AppPreferences
import javax.inject.Inject

@HiltViewModel
class RootViewModel @Inject constructor(
    private val appPreferences: AppPreferences
) : ViewModel() {

    val onboardingCompleted: Boolean =
        appPreferences.isOnboardingCompleted()
}