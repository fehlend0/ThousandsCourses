package ru.vchernysheva.thousandscourses.feature.main

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import ru.vchernysheva.thousandscourses.feature.main.bottomBar.BottomBar
import ru.vchernysheva.thousandscourses.feature.main.coursesCollection.CoursesCollectionViewModel
import ru.vchernysheva.thousandscourses.core.navigation.Routes
import ru.vchernysheva.thousandscourses.feature.favorites.FavouritesView
import ru.vchernysheva.thousandscourses.feature.favorites.FavouritesViewModel
import ru.vchernysheva.thousandscourses.feature.main.courseDetails.CourseDetailsView
import ru.vchernysheva.thousandscourses.feature.main.courseDetails.CourseDetailsViewModel
import ru.vchernysheva.thousandscourses.feature.main.coursesCollection.CoursesCollectionView
import ru.vchernysheva.thousandscourses.feature.profile.ProfileView
import ru.vchernysheva.thousandscourses.feature.profile.ProfileViewModel

@Composable
fun MainView() {
    val navController = rememberNavController()

    Scaffold(
        contentWindowInsets = WindowInsets(0),
        bottomBar = {
            BottomBar(navController = navController)
        }) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Routes.COURSES_COLLECTION,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(route = Routes.COURSES_COLLECTION) {
                val coursesCollectionViewModel: CoursesCollectionViewModel = hiltViewModel()
                CoursesCollectionView(
                    viewModel = coursesCollectionViewModel,
                    // navigateToCourseDetailsView = { navController.navigate(route = "courseDetailsView/${it}") }
                )
            }

            composable(route = Routes.COURSE_DETAILS) { // "/{id}"
                val courseDetailsViewModel: CourseDetailsViewModel = hiltViewModel()
                CourseDetailsView(
                    viewModel = courseDetailsViewModel
                )
            }

            composable(route = Routes.FAVOURITES) {
                val favouritesViewModel: FavouritesViewModel = hiltViewModel()
                FavouritesView(
                    viewModel = favouritesViewModel
                )
            }

            composable(route = Routes.PROFILE) {
                val profileViewModel: ProfileViewModel = hiltViewModel()
                ProfileView(
                    viewModel = profileViewModel
                )
            }
        }
    }
}
