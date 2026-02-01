package ru.vchernysheva.thousandscourses.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import ru.vchernysheva.thousandscourses.data.courses.database.CourseDao
import ru.vchernysheva.thousandscourses.data.courses.database.CourseDatabase
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideCourseDatabase(
        @ApplicationContext context: Context
    ): CourseDatabase =
        Room.databaseBuilder(
            context,
            CourseDatabase::class.java,
            "courses.db"
        ).build()

    @Provides
    fun provideCourseDao(db: CourseDatabase): CourseDao = db.courseDao()
}
