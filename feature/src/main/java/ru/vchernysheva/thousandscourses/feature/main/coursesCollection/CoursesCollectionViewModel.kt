package ru.vchernysheva.thousandscourses.feature.main.coursesCollection

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.vchernysheva.thousandscourses.core.date.toSortableLocalDate
import ru.vchernysheva.thousandscourses.domain.courses.repository.CourseRepository
import ru.vchernysheva.thousandscourses.domain.courses.model.Course
import ru.vchernysheva.thousandscourses.domain.courses.util.SortOrder
import javax.inject.Inject

@HiltViewModel
class CoursesCollectionViewModel @Inject constructor(
    private val repository: CourseRepository
) : ViewModel() {
    private var _sortOrder = MutableStateFlow(SortOrder.Unsorted)

    val courses: StateFlow<List<Course>> =
        repository.observeCourses()
            .combine(_sortOrder) { list, order ->
                when (order) {
                    SortOrder.Unsorted -> list
                    SortOrder.NewestFirst -> list.sortedByDescending { it.publishDate.toSortableLocalDate() }
                    SortOrder.OldestFirst -> list.sortedBy { it.publishDate.toSortableLocalDate() }
                }
            }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun togglePublishDateSort() {
        _sortOrder.update { current ->
            when (current) {
                SortOrder.Unsorted -> SortOrder.NewestFirst
                SortOrder.NewestFirst -> SortOrder.OldestFirst
                SortOrder.OldestFirst -> SortOrder.NewestFirst
            }
        }
        setIsSortOrderChanged()
    }

    fun setIsSortOrderChanged() {
        _isSortOrderChanged.value = !_isSortOrderChanged.value
    }

    private var _isSortOrderChanged = MutableStateFlow(false)
    val isSortOrderChanged: StateFlow<Boolean> = _isSortOrderChanged.asStateFlow()

    private var _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    private var _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init {
        viewModelScope.launch {
            val hasData = repository.hasCourses()
            if (!hasData) loadCourses()
        }
    }

    private suspend fun loadCourses() {
        _isLoading.value = true
        try {
            repository.refreshCourses()
            _error.value = null
        } catch (e: Exception) {
            _error.value = e.message
        } finally {
            _isLoading.value = false
        }
    }

    fun onBookmarkClick(courseId: Int) = viewModelScope.launch {
        repository.toggleLike(courseId)
    }
}
