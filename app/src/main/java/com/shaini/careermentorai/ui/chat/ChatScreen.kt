package com.shaini.careermentorai.ui.chat

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.shaini.careermentorai.viewmodel.ChatViewModel

@Composable
fun ChatScreen(viewModel: ChatViewModel, apiKey: String) {
    var text by remember { mutableStateOf("") }
    val response by viewModel.response.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        LazyColumn(modifier = Modifier.weight(1f)) {
            item {
                Text("AI: $response")
            }
        }

        Row {
            TextField(
                value = text,
                onValueChange = { text = it },
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = {
                viewModel.ask(text, apiKey)
                text = ""
            }) {
                Text("Send")
            }
        }
    }
}