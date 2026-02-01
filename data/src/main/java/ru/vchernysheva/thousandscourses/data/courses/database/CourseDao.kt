package ru.vchernysheva.thousandscourses.data.courses.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CourseDao {
    @Query("SELECT * FROM courses_table")
    fun getAllCourses(): Flow<List<CourseEntity>>

    @Query("SELECT * FROM courses_table WHERE has_like = 1")
    fun getLikedCourses(): Flow<List<CourseEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(items: List<CourseEntity>)

    @Query("SELECT COUNT(*) FROM courses_table")
    suspend fun countCourses(): Int

    @Query(
        """
    UPDATE courses_table
    SET has_like = NOT has_like
    WHERE id = :courseId
"""
    )
    suspend fun toggleLike(courseId: Int)
}
