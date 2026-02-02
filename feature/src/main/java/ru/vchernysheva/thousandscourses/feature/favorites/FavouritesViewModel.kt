package ru.vchernysheva.thousandscourses.feature.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import ru.vchernysheva.thousandscourses.domain.courses.repository.CourseRepository
import ru.vchernysheva.thousandscourses.domain.courses.model.Course
import javax.inject.Inject

@HiltViewModel
class FavouritesViewModel @Inject constructor(
    private val repository: CourseRepository
) : ViewModel() {

    val courses: StateFlow<List<Course>> =
        repository.getLikedCourses()
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun onBookmarkClick(courseId: Int) = viewModelScope.launch {
        repository.toggleLike(courseId)
    }
}