package com.shaini.careermentorai

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.hilt.navigation.compose.hiltViewModel
import com.shaini.careermentorai.ui.navigation.CareerNavGraph
import com.shaini.careermentorai.util.ApiKeyProvider
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject lateinit var apiKeyProvider: ApiKeyProvider

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val viewModel = hiltViewModel<com.shaini.careermentorai.viewmodel.ChatViewModel>()
            CareerNavGraph(viewModel, apiKeyProvider.apiKey)
        }
    }
}
