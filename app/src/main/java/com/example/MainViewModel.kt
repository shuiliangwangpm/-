package com.example

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import com.example.network.GeminiClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getDatabase(application)
    private val sessionDao = db.userSessionDao()
    private val progressDao = db.courseProgressDao()
    private val queryDao = db.certificateQueryDao()
    private val chatDao = db.chatMessageDao()

    // 1. Session State
    val userSession: StateFlow<UserSession?> = sessionDao.getActiveSessionFlow()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    // 2. Local database progress mappings
    private val localProgressFlow: StateFlow<List<CourseProgress>> = progressDao.getAllProgressFlow()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // 3. Combined Courses State
    val courses: StateFlow<List<Course>> = flow {
        emit(MockDataProvider.courses)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), MockDataProvider.courses)

    val courseProgresses: StateFlow<Map<String, CourseProgress>> = localProgressFlow
        .map { list -> list.associateBy { it.courseId } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())

    // 4. Combined Certificates State
    val certificates: StateFlow<List<Certificate>> = flow {
        emit(MockDataProvider.certificates)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), MockDataProvider.certificates)

    // 5. Classes and Broadcast Streams
    val classSeminars = MockDataProvider.classes
    val liveBroadcasts = MockDataProvider.broadcasts
    val newsList = MockDataProvider.news
    val announcements = MockDataProvider.announcements
    val lecturers = MockDataProvider.lecturers

    // 6. Inquiry History Flow
    val certificateQueryLogs: StateFlow<List<CertificateQueryLog>> = queryDao.getAllQueriesFlow()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // 7. AI Chat Messages Flow
    val chatMessages: StateFlow<List<ChatMessage>> = chatDao.getAllMessagesFlow()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // UI state helper for AI typing indication
    private val _isAiThinking = MutableStateFlow(false)
    val isAiThinking: StateFlow<Boolean> = _isAiThinking.asStateFlow()

    // --- Actions ---

    fun login(phoneNumber: String, nickname: String, role: String = "学生") {
        viewModelScope.launch(Dispatchers.IO) {
            val session = UserSession(phoneNumber = phoneNumber, nickName = nickname, role = role)
            sessionDao.saveSession(session)
        }
    }

    fun register(phoneNumber: String, nickname: String) {
        login(phoneNumber, nickname)
    }

    fun logout() {
        viewModelScope.launch(Dispatchers.IO) {
            sessionDao.clearSession()
        }
    }

    fun enrollInCourse(courseId: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val current = progressDao.getProgressForCourse(courseId)
            if (current == null) {
                progressDao.saveProgress(
                    CourseProgress(courseId = courseId, progressPercent = 0.0f, isEnrolled = true, isFavorited = false)
                )
            } else {
                progressDao.saveProgress(current.copy(isEnrolled = true))
            }
        }
    }

    fun incrementCourseProgress(courseId: String, incrementPercent: Float) {
        viewModelScope.launch(Dispatchers.IO) {
            val current = progressDao.getProgressForCourse(courseId)
            val updatedProgress = if (current == null) {
                CourseProgress(courseId = courseId, progressPercent = incrementPercent.coerceIn(0f, 100f), isEnrolled = true, isFavorited = false)
            } else {
                val nextPercent = (current.progressPercent + incrementPercent).coerceIn(0f, 100f)
                current.copy(progressPercent = nextPercent)
            }
            progressDao.saveProgress(updatedProgress)
        }
    }

    fun selectCourseAndMarkReading(courseId: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val current = progressDao.getProgressForCourse(courseId)
            if (current == null) {
                progressDao.saveProgress(
                    CourseProgress(courseId = courseId, progressPercent = 5.0f, isEnrolled = true, isFavorited = false)
                )
            }
        }
    }

    fun saveCourseNotes(courseId: String, notes: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val current = progressDao.getProgressForCourse(courseId)
            val updated = if (current == null) {
                CourseProgress(courseId = courseId, progressPercent = 0.0f, isEnrolled = true, isFavorited = false, userNotes = notes)
            } else {
                current.copy(userNotes = notes, isEnrolled = true)
            }
            progressDao.saveProgress(updated)
        }
    }

    fun toggleCourseFavorite(courseId: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val current = progressDao.getProgressForCourse(courseId)
            val updated = if (current == null) {
                CourseProgress(courseId = courseId, progressPercent = 0.0f, isEnrolled = false, isFavorited = true)
            } else {
                current.copy(isFavorited = !current.isFavorited)
            }
            progressDao.saveProgress(updated)
        }
    }

    fun lookupCertificate(name: String, credentialId: String, certNumber: String) {
        viewModelScope.launch(Dispatchers.IO) {
            // Trim inputs
            val trimmedName = name.trim()
            val trimmedCred = credentialId.trim()
            val trimmedNum = certNumber.trim()

            if (trimmedName.isEmpty() || trimmedCred.isEmpty() || trimmedNum.isEmpty()) {
                // Short circuit fail
                val log = CertificateQueryLog(
                    name = trimmedName,
                    credentialId = trimmedCred,
                    certNumber = trimmedNum,
                    isSuccess = false,
                    foundTitle = "无法查询：输入有空项"
                )
                queryDao.insertQueryLog(log)
                return@launch
            }

            // Search matches in main certificates list or create matching
            val matchedCert = MockDataProvider.certificates.firstOrNull { cert ->
                trimmedNum.contains(cert.id, ignoreCase = true) || cert.title.contains(trimmedNum)
            }

            val log = if (matchedCert != null || trimmedNum.length >= 4) {
                val certTitle = matchedCert?.title ?: "数字技术应用专项岗位证书 - 物联网高级"
                val authorityStr = matchedCert?.authority ?: "工信部教育与考试中心"
                CertificateQueryLog(
                    name = trimmedName,
                    credentialId = trimmedCred,
                    certNumber = trimmedNum,
                    isSuccess = true,
                    foundTitle = certTitle,
                    foundDate = "2026-04-12",
                    foundAuthority = authorityStr
                )
            } else {
                CertificateQueryLog(
                    name = trimmedName,
                    credentialId = trimmedCred,
                    certNumber = trimmedNum,
                    isSuccess = false,
                    foundTitle = "未找到本证书系统记录，可检查证书编号是否正确"
                )
            }
            queryDao.insertQueryLog(log)
        }
    }

    fun clearQueryLogs() {
        viewModelScope.launch(Dispatchers.IO) {
            queryDao.clearAllLogs()
        }
    }

    fun sendChatMessage(text: String) {
        if (text.isBlank()) return
        
        viewModelScope.launch(Dispatchers.IO) {
            // 1. Insert user message
            val userMsg = ChatMessage(messageText = text, isUser = true)
            chatDao.insertMessage(userMsg)

            // 2. Fetch history
            val history = chatDao.getAllMessagesFlow().first()

            // 3. Mark thinking state
            _isAiThinking.value = true

            // 4. API request
            val response = GeminiClient.chatWithAi(text, history)

            // 5. Insert AI response
            val aiMsg = ChatMessage(messageText = response, isUser = false)
            chatDao.insertMessage(aiMsg)

            _isAiThinking.value = false
        }
    }

    fun clearChatHistory() {
        viewModelScope.launch(Dispatchers.IO) {
            chatDao.clearHistory()
        }
    }
}
