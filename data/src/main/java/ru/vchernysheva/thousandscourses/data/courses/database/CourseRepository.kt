package ru.vchernysheva.thousandscourses.data.courses.database

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import ru.vchernysheva.thousandscourses.data.courses.database.mapper.toCourse
import ru.vchernysheva.thousandscourses.data.courses.database.mapper.toEntity
import ru.vchernysheva.thousandscourses.data.courses.service.dto.Course
import ru.vchernysheva.thousandscourses.data.courses.service.CoursesApiDataSource
import javax.inject.Inject

class CourseRepository @Inject constructor(
    private val api: CoursesApiDataSource,
    private val dao: CourseDao,
) {
    fun observeCourses(): Flow<List<Course>> =
        dao.getAllCourses().map { list -> list.map { it.toCourse() } }

    fun getLikedCourses(): Flow<List<Course>> =
        dao.getLikedCourses().map { list -> list.map { it.toCourse() } }

    suspend fun hasCourses(): Boolean {
        return dao.countCourses() > 0
    }

    suspend fun refreshCourses() {
        val entities = api.loadCourses().courses.map { it.toEntity() }
        dao.upsertAll(entities)
    }

    suspend fun toggleLike(courseId: Int) {
        dao.toggleLike(courseId)
    }
}
