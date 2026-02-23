package com.shaini.careermentorai.util

import javax.inject.Inject
import javax.inject.Singleton
import com.shaini.careermentorai.BuildConfig

@Singleton
class ApiKeyProvider @Inject constructor() {
    val apiKey: String = BuildConfig.OPENAI_API_KEY
}