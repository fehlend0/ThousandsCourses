package ru.vchernysheva.thousandscourses.data.courses.database

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import ru.vchernysheva.thousandscourses.data.courses.database.mapper.toCourse
import ru.vchernysheva.thousandscourses.data.courses.database.mapper.toEntity
import ru.vchernysheva.thousandscourses.data.courses.service.CoursesApiDataSource
import ru.vchernysheva.thousandscourses.domain.courses.repository.CourseRepository
import ru.vchernysheva.thousandscourses.domain.courses.model.Course
import javax.inject.Inject

class CourseRepositoryImpl @Inject constructor(
    private val api: CoursesApiDataSource,
    private val dao: CourseDao,
) : CourseRepository {
    override fun observeCourses(): Flow<List<Course>> =
        dao.getAllCourses().map { list -> list.map { it.toCourse() } }

    override fun getLikedCourses(): Flow<List<Course>> =
        dao.getLikedCourses().map { list -> list.map { it.toCourse() } }

    override suspend fun hasCourses(): Boolean {
        return dao.countCourses() > 0
    }

    override suspend fun refreshCourses() {
        val entities = api.loadCourses().courses.map { it.toEntity() }
        dao.upsertAll(entities)
    }

    override suspend fun toggleLike(courseId: Int) {
        dao.toggleLike(courseId)
    }
}
