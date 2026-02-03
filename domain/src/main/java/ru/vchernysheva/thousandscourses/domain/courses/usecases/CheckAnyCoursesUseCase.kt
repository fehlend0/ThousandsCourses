package ru.vchernysheva.thousandscourses.domain.courses.usecases

import ru.vchernysheva.thousandscourses.domain.courses.repository.CourseRepository
import javax.inject.Inject

class CheckAnyCoursesUseCase @Inject constructor(
    private val repository: CourseRepository
) {
    suspend operator fun invoke(): Boolean = repository.hasCourses()
}