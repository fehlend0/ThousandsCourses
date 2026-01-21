package ru.vchernysheva.thousandscourses.service

import ru.vchernysheva.thousandscourses.model.CoursesResponse
import ru.vchernysheva.thousandscourses.storage.ExternalLinks
import javax.inject.Inject

class CoursesApiDataSource @Inject constructor(
    private val api: CourseApi
) {
    suspend fun loadCourses(): CoursesResponse =
        api.getCourses(ExternalLinks.COURSES)
}
