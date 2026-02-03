package ru.vchernysheva.thousandscourses.domain.courses.usecases

import ru.vchernysheva.thousandscourses.domain.courses.repository.CourseRepository
import javax.inject.Inject

class ToggleLikeUseCase @Inject constructor(
    private val repository: CourseRepository
) {
    suspend operator fun invoke(courseId: Int) = repository.toggleLike(courseId = courseId)
}