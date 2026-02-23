package com.shaini.careermentorai.data.api

import com.shaini.careermentorai.data.model.ChatRequest
import com.shaini.careermentorai.data.model.ChatResponse
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST

interface OpenAIService {

    @POST("chat/completions")
    suspend fun getCareerAdvice(
        @Header("Authorization") apiKey: String,
        @Body request: ChatRequest
    ): ChatResponse
}