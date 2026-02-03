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
import ru.vchernysheva.thousandscourses.domain.courses.model.Course
import ru.vchernysheva.thousandscourses.domain.courses.usecases.CheckAnyCoursesUseCase
import ru.vchernysheva.thousandscourses.domain.courses.usecases.GetCoursesUseCase
import ru.vchernysheva.thousandscourses.domain.courses.usecases.RefreshCoursesUseCase
import ru.vchernysheva.thousandscourses.domain.courses.usecases.SetCoursesOrderUseCase
import ru.vchernysheva.thousandscourses.domain.courses.usecases.ToggleFavoriteUseCase
import ru.vchernysheva.thousandscourses.domain.courses.usecases.TogglePublishDateSortUseCase
import ru.vchernysheva.thousandscourses.domain.courses.util.SortOrder
import javax.inject.Inject

@HiltViewModel
class CoursesCollectionViewModel @Inject constructor(
    getCourses: GetCoursesUseCase,
    private val toggleLike: ToggleFavoriteUseCase,
    private val togglePublishDateSort: TogglePublishDateSortUseCase,
    private val checkAnyCourses: CheckAnyCoursesUseCase,
    private val refreshCourses: RefreshCoursesUseCase,
    private val setCoursesOrder: SetCoursesOrderUseCase
) : ViewModel() {
    private var _sortOrder = MutableStateFlow(SortOrder.Unsorted)

    val courses: StateFlow<List<Course>> =
        getCourses()
            .combine(_sortOrder) { list, order ->
                setCoursesOrder(list = list, order = order)
            }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun togglePublishDateSort() {
        _sortOrder.update { current ->
            togglePublishDateSort(currentSortOrder = current)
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
            if (!checkAnyCourses()) loadCourses()
        }
    }

    private suspend fun loadCourses() {
        _isLoading.value = true
        try {
            refreshCourses()
            _error.value = null
        } catch (e: Exception) {
            _error.value = e.message
        } finally {
            _isLoading.value = false
        }
    }

    fun onBookmarkClick(courseId: Int) = viewModelScope.launch {
        toggleLike(courseId = courseId)
    }
}
