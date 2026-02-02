package ru.vchernysheva.thousandscourses.data.courses.service.dto

import ru.vchernysheva.thousandscourses.domain.courses.model.Course

data class CoursesResponse(
    val courses: List<Course>
)
