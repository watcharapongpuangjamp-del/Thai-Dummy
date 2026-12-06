package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.LobbyScreen
import com.example.ui.screens.TableScreen
import com.example.ui.theme.ThaiDummyTheme
import com.example.viewmodel.GameViewModel

class MainActivity : ComponentActivity() {
  private val viewModel: GameViewModel by viewModels()

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      ThaiDummyTheme {
        val userProfile by viewModel.userProfile.collectAsState()
        val currentRoom by viewModel.currentRoom.collectAsState()

        when {
          userProfile == null -> {
            AuthScreen(viewModel = viewModel)
          }
          currentRoom != null -> {
            TableScreen(
              viewModel = viewModel,
              onBack = {
                // leave room
              }
            )
          }
          else -> {
            LobbyScreen(
              viewModel = viewModel,
              onEnterRoom = { room ->
                // room joined
              }
            )
          }
        }
      }
    }
  }
}
