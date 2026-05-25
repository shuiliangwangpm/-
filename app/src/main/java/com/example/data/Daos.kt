package com.example.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface UserSessionDao {
    @Query("SELECT * FROM user_session WHERE id = 1 LIMIT 1")
    fun getActiveSessionFlow(): Flow<UserSession?>

    @Query("SELECT * FROM user_session WHERE id = 1 LIMIT 1")
    suspend fun getActiveSession(): UserSession?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveSession(session: UserSession)

    @Query("DELETE FROM user_session WHERE id = 1")
    suspend fun clearSession()
}

@Dao
interface CourseProgressDao {
    @Query("SELECT * FROM course_progress")
    fun getAllProgressFlow(): Flow<List<CourseProgress>>

    @Query("SELECT * FROM course_progress WHERE courseId = :courseId LIMIT 1")
    suspend fun getProgressForCourse(courseId: String): CourseProgress?

    @Query("SELECT * FROM course_progress WHERE courseId = :courseId LIMIT 1")
    fun getProgressForCourseFlow(courseId: String): Flow<CourseProgress?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveProgress(progress: CourseProgress)
}

@Dao
interface CertificateQueryDao {
    @Query("SELECT * FROM certificate_query ORDER BY queryTime DESC")
    fun getAllQueriesFlow(): Flow<List<CertificateQueryLog>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQueryLog(log: CertificateQueryLog)

    @Query("DELETE FROM certificate_query")
    suspend fun clearAllLogs()
}

@Dao
interface ChatMessageDao {
    @Query("SELECT * FROM chat_message ORDER BY timestamp ASC")
    fun getAllMessagesFlow(): Flow<List<ChatMessage>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMessage(message: ChatMessage)

    @Query("DELETE FROM chat_message")
    suspend fun clearHistory()
}
