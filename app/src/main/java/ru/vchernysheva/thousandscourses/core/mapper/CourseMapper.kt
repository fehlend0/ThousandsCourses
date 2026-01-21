package ru.vchernysheva.thousandscourses.core.mapper

import ru.vchernysheva.thousandscourses.database.CourseEntity
import ru.vchernysheva.thousandscourses.model.Course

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
