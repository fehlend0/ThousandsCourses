package ru.vchernysheva.thousandscourses.feature.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import ru.vchernysheva.thousandscourses.domain.courses.model.Course
import ru.vchernysheva.thousandscourses.domain.courses.usecases.GetLikedCoursesUseCase
import ru.vchernysheva.thousandscourses.domain.courses.usecases.ToggleLikeUseCase
import javax.inject.Inject

@HiltViewModel
class FavouritesViewModel @Inject constructor(
    private val toggleLike: ToggleLikeUseCase,
    getLikedCourses: GetLikedCoursesUseCase
) : ViewModel() {

    val courses: StateFlow<List<Course>> =
        getLikedCourses()
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun onBookmarkClick(courseId: Int) = viewModelScope.launch {
        toggleLike(courseId = courseId)
    }
}