package ru.vchernysheva.thousandscourses.domain.courses.usecases

import ru.vchernysheva.thousandscourses.domain.courses.util.SortOrder
import javax.inject.Inject

class TogglePublishDateSortUseCase @Inject constructor() {
    operator fun invoke(currentSortOrder: SortOrder): SortOrder =
        when (currentSortOrder) {
            SortOrder.Unsorted -> SortOrder.NewestFirst
            SortOrder.NewestFirst -> SortOrder.OldestFirst
            SortOrder.OldestFirst -> SortOrder.NewestFirst
        }
}