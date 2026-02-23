package com.shaini.careermentorai.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.shaini.careermentorai.ui.chat.ChatScreen
import com.shaini.careermentorai.ui.home.HomeScreen
import com.shaini.careermentorai.viewmodel.ChatViewModel

@Composable
fun CareerNavGraph(viewModel: ChatViewModel, apiKey: String) {
    val navController = rememberNavController()

    NavHost(navController, startDestination = "home") {
        composable("home") {
            HomeScreen { navController.navigate("chat") }
        }
        composable("chat") {
            ChatScreen(viewModel, apiKey)
        }
    }
}