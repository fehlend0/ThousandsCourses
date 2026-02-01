package ru.vchernysheva.thousandscourses.data.courses.service

import retrofit2.http.GET
import retrofit2.http.Url
import ru.vchernysheva.thousandscourses.data.courses.service.dto.CoursesResponse

interface CourseApi {
    @GET
    suspend fun getCourses(@Url url: String): CoursesResponse
}
