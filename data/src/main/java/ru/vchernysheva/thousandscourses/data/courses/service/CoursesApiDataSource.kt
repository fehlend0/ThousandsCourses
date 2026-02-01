package ru.vchernysheva.thousandscourses.data.courses.service

import ru.vchernysheva.thousandscourses.data.courses.service.dto.CoursesResponse
import ru.vchernysheva.thousandscourses.core.links.ExternalLinks
import javax.inject.Inject

class CoursesApiDataSource @Inject constructor(
    private val api: CourseApi
) {
    suspend fun loadCourses(): CoursesResponse =
        api.getCourses(ExternalLinks.COURSES)
}
