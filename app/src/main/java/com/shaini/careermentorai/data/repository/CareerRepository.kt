package com.shaini.careermentorai.data.repository

import com.shaini.careermentorai.data.api.OpenAIService
import com.shaini.careermentorai.data.model.ChatRequest
import com.shaini.careermentorai.data.model.Message
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CareerRepository @Inject constructor(
    private val api: OpenAIService
) {
    suspend fun getAdvice(prompt: String, apiKey: String): String {
        val request = ChatRequest(
            messages = listOf(Message("user", prompt))
        )
        return api.getCareerAdvice("Bearer $apiKey", request)
            .choices.firstOrNull()?.message?.content ?: "No response"
    }
}