package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Casino
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.credentials.CredentialManager
import com.example.ui.theme.CasinoGreen
import com.example.ui.theme.CasinoGreenDark
import com.example.ui.theme.GoldPrimary
import com.example.viewmodel.GameViewModel

@Composable
fun AuthScreen(viewModel: GameViewModel) {
  val context = LocalContext.current
  val isLoading by viewModel.isLoading.collectAsState()

  Box(
    modifier = Modifier
      .fillMaxSize()
      .background(
        Brush.verticalGradient(
          colors = listOf(CasinoGreenDark, CasinoGreen, Color(0xFF041808))
        )
      )
      .padding(24.dp),
    contentAlignment = Alignment.Center
  ) {
    Column(
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.Center,
      modifier = Modifier.widthIn(max = 400.dp)
    ) {
      Icon(
        imageVector = Icons.Default.Casino,
        contentDescription = "Casino Icon",
        tint = GoldPrimary,
        modifier = Modifier.size(80.dp)
      )
      Spacer(modifier = Modifier.height(16.dp))
      Text(
        text = "THAI DUMMY VIP",
        fontSize = 32.sp,
        fontWeight = FontWeight.Bold,
        color = GoldPrimary,
        textAlign = TextAlign.Center
      )
      Spacer(modifier = Modifier.height(8.dp))
      Text(
        text = "Online Multiplayer Card Game with Real-time Chat & Leaderboards",
        fontSize = 14.sp,
        color = Color.LightGray,
        textAlign = TextAlign.Center
      )
      Spacer(modifier = Modifier.height(48.dp))

      if (isLoading) {
        CircularProgressIndicator(color = GoldPrimary)
      } else {
        Button(
          onClick = {
            val credentialManager = CredentialManager.create(context)
            // Use dummy web client id or context string
            val webClientId = context.getString(
              context.resources.getIdentifier("default_web_client_id", "string", context.packageName)
                .takeIf { it != 0 } ?: android.R.string.ok
            )
            viewModel.signInWithGoogle(credentialManager, webClientId)
          },
          colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary, contentColor = Color.Black),
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
        ) {
          Text(
            text = "Sign in with Google",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
          )
        }
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedButton(
          onClick = { viewModel.loginAsGuest() },
          colors = ButtonDefaults.outlinedButtonColors(contentColor = GoldPrimary),
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
        ) {
          Text(
            text = "Play as Guest (Quick Start)",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
          )
        }
      }
    }
  }
}
