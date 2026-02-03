package ru.vchernysheva.thousandscourses.domain.courses.usecases

import kotlinx.coroutines.flow.Flow
import ru.vchernysheva.thousandscourses.domain.courses.model.Course
import ru.vchernysheva.thousandscourses.domain.courses.repository.CourseRepository
import javax.inject.Inject

class GetLikedCoursesUseCase @Inject constructor(
    private val repository: CourseRepository
) {
    operator fun invoke(): Flow<List<Course>> = repository.getLikedCourses()
}