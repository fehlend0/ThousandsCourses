package ru.vchernysheva.thousandscourses.data.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import ru.vchernysheva.thousandscourses.data.preferences.AppPreferencesImpl
import ru.vchernysheva.thousandscourses.domain.auth.preferences.AppPreferences

@Module
@InstallIn(SingletonComponent::class)
abstract class PreferencesModule {

    @Binds
    abstract fun bindOnboardingPreferences(
        impl: AppPreferencesImpl
    ): AppPreferences
}
