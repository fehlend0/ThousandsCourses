package ru.vchernysheva.thousandscourses.domain.courses.usecases

import ru.vchernysheva.thousandscourses.core.date.toSortableLocalDate
import ru.vchernysheva.thousandscourses.domain.courses.model.Course
import ru.vchernysheva.thousandscourses.domain.courses.util.SortOrder
import javax.inject.Inject

class SetCoursesOrderUseCase @Inject constructor() {
    operator fun invoke(list: List<Course>, order: SortOrder): List<Course> =
        when (order) {
            SortOrder.Unsorted -> list
            SortOrder.NewestFirst -> list.sortedByDescending { it.publishDate.toSortableLocalDate() }
            SortOrder.OldestFirst -> list.sortedBy { it.publishDate.toSortableLocalDate() }
        }
}