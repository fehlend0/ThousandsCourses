package ru.vchernysheva.thousandscourses.data.courses.database.mapper

import ru.vchernysheva.thousandscourses.data.courses.database.CourseEntity
import ru.vchernysheva.thousandscourses.domain.courses.model.Course

fun Course.toEntity(): CourseEntity = CourseEntity(
    id = id,
    title = title,
    text = text,
    price = price,
    rate = rate,
    startDate = startDate,
    hasLike = hasLike,
    publishDate = publishDate
)

fun CourseEntity.toCourse(): Course = Course(
    id = id,
    title = title,
    text = text,
    price = price,
    rate = rate,
    startDate = startDate,
    hasLike = hasLike,
    publishDate = publishDate
)
