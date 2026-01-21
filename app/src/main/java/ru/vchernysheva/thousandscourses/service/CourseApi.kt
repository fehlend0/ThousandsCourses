package ru.vchernysheva.thousandscourses.service

import retrofit2.http.GET
import retrofit2.http.Url
import ru.vchernysheva.thousandscourses.model.CoursesResponse

interface CourseApi {
    @GET
    suspend fun getCourses(@Url url: String): CoursesResponse
}
