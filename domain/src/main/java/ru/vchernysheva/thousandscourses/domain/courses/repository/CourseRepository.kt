package ru.vchernysheva.thousandscourses.domain.courses.repository

import kotlinx.coroutines.flow.Flow
import ru.vchernysheva.thousandscourses.domain.courses.model.Course

interface CourseRepository {
    fun observeCourses(): Flow<List<Course>>
    fun getLikedCourses(): Flow<List<Course>>
    suspend fun hasCourses(): Boolean
    suspend fun refreshCourses()
    suspend fun toggleLike(courseId: Int)
}