package ru.vchernysheva.thousandscourses.view.root

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import ru.vchernysheva.thousandscourses.storage.Routes
import ru.vchernysheva.thousandscourses.view.main.MainView
import ru.vchernysheva.thousandscourses.view.root.onboarding.OnboardingView
import ru.vchernysheva.thousandscourses.view.root.onboarding.OnboardingViewModel
import ru.vchernysheva.thousandscourses.view.root.signIn.SignInView
import ru.vchernysheva.thousandscourses.view.root.signIn.SignInViewModel

@Composable
fun RootView(modifier: Modifier) {
    val rootViewModel: RootViewModel = hiltViewModel()

    val navController = rememberNavController()
    NavHost(
        navController, startDestination =
            if (!rootViewModel.onboardingCompleted) {
                Routes.ONBOARDING
            } else {
                Routes.SIGN_IN
            },
        modifier = modifier
    ) {
        composable(route = Routes.ONBOARDING) {
            val onboardingViewModel: OnboardingViewModel = hiltViewModel()
            OnboardingView(
                viewModel = onboardingViewModel,
                navigateToSignInView = { navController.navigate(Routes.SIGN_IN) }
            )
        }
        composable(route = Routes.SIGN_IN) {
            val signInViewModel: SignInViewModel = hiltViewModel()
            SignInView(
                viewModel = signInViewModel,
                navigateToMainView = { navController.navigate(Routes.MAIN) }
            )
        }

        composable(route = Routes.MAIN) {
            MainView()
        }
    }
}