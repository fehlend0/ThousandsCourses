package ru.vchernysheva.thousandscourses.data.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import ru.vchernysheva.thousandscourses.data.courses.database.CourseRepositoryImpl
import ru.vchernysheva.thousandscourses.domain.courses.repository.CourseRepository

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindCourseRepository(
        impl: CourseRepositoryImpl
    ): CourseRepository
}
