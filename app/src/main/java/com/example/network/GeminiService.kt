package com.example.network

import com.squareup.moshi.JsonClass
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Query
import java.util.concurrent.TimeUnit
import com.example.BuildConfig

@JsonClass(generateAdapter = true)
data class GeminiRequest(
    val contents: List<Content>,
    val systemInstruction: Content? = null
)

@JsonClass(generateAdapter = true)
data class Content(
    val parts: List<Part>
)

@JsonClass(generateAdapter = true)
data class Part(
    val text: String
)

@JsonClass(generateAdapter = true)
data class GeminiResponse(
    val candidates: List<Candidate>?
)

@JsonClass(generateAdapter = true)
data class Candidate(
    val content: Content?
)

interface GeminiApiService {
    @POST("v1beta/models/gemini-3.5-flash:generateContent")
    suspend fun generateContent(
        @Query("key") apiKey: String,
        @Body request: GeminiRequest
    ): GeminiResponse
}

object GeminiClient {
    private const val BASE_URL = "https://generativelanguage.googleapis.com/"

    private val moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()

    private val okHttpClient = OkHttpClient.Builder()
        .connectTimeout(60, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(60, TimeUnit.SECONDS)
        .build()

    val service: GeminiApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
            .create(GeminiApiService::class.java)
    }

    suspend fun chatWithAi(prompt: String, chatHistory: List<com.example.data.ChatMessage>): String {
        val apiKey = BuildConfig.GEMINI_API_KEY
        if (apiKey.isEmpty() || apiKey == "MY_GEMINI_API_KEY") {
            return "提示：请配置 AI Studio 的 Secrets 面板并填入有效的 GEMINI_API_KEY。作为智能学习助手，我认为学无止境！\n\n您刚才问的是：\"$prompt\""
        }

        // Construct contents
        val contents = mutableListOf<Content>()
        
        // Add historical turns
        chatHistory.takeLast(10).forEach { msg ->
            contents.add(Content(listOf(Part(msg.messageText))))
        }
        
        // Add current prompt
        contents.add(Content(listOf(Part(prompt))))

        val systemInstruction = Content(
            listOf(
                Part(
                    "You are '远大才华 AI学业导师' (Yuanda Caihua AI Study Mentor). " +
                    "Your role is to guide vocational software, IoT, Artificial Inteligence, and Big Data students. " +
                    "Answer in professional, warm, helpful, and concise Chinese. Keep formatting elegant and readable with markdown points."
                )
            )
        )

        val request = GeminiRequest(contents = contents, systemInstruction = systemInstruction)
        return try {
            val response = service.generateContent(apiKey, request)
            response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text 
                ?: "学业导师未能生成回答，请稍后再试。"
        } catch (e: Exception) {
            "无法连接到服务端 AI：${e.localizedMessage ?: e.message}\n\n（提示：AI学业导师目前在单机模拟状态下为您指导，可随时复习职业认证考点。学习加油！）"
        }
    }
}
