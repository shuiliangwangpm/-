package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity(tableName = "user_session")
data class UserSession(
    @PrimaryKey val id: Int = 1,
    val phoneNumber: String,
    val nickName: String,
    val role: String = "学生",
    val loginTime: Long = System.currentTimeMillis()
) : Serializable

@Entity(tableName = "course_progress")
data class CourseProgress(
    @PrimaryKey val courseId: String,
    val progressPercent: Float, // 0.0 to 100.0f
    val isEnrolled: Boolean,
    val isFavorited: Boolean,
    val userNotes: String = ""
) : Serializable

@Entity(tableName = "certificate_query")
data class CertificateQueryLog(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val credentialId: String,
    val certNumber: String,
    val queryTime: Long = System.currentTimeMillis(),
    val isSuccess: Boolean,
    val foundTitle: String = "",
    val foundDate: String = "",
    val foundAuthority: String = ""
) : Serializable

@Entity(tableName = "chat_message")
data class ChatMessage(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val messageText: String,
    val isUser: Boolean,
    val timestamp: Long = System.currentTimeMillis()
) : Serializable
