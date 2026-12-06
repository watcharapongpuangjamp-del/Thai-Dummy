package com.example.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.GoldPrimary
import com.example.viewmodel.GameViewModel

@Composable
fun StatsScreen(viewModel: GameViewModel) {
  val userProfile by viewModel.userProfile.collectAsState()

  Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
    Text(
      text = "Player Statistics",
      fontSize = 22.sp,
      fontWeight = FontWeight.Bold,
      color = MaterialTheme.colorScheme.onSurface
    )
    Spacer(modifier = Modifier.height(16.dp))

    Card(
      shape = RoundedCornerShape(16.dp),
      colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
      modifier = Modifier.fillMaxWidth()
    ) {
      Column(modifier = Modifier.padding(20.dp)) {
        Text(userProfile?.displayName ?: "Player", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = GoldPrimary)
        Spacer(modifier = Modifier.height(12.dp))
        Text("Total Wins: ${userProfile?.wins ?: 0}", fontSize = 16.sp)
        Spacer(modifier = Modifier.height(6.dp))
        Text("Total Losses: ${userProfile?.losses ?: 0}", fontSize = 16.sp)
        Spacer(modifier = Modifier.height(6.dp))
        Text("Current Chips: ${userProfile?.chips ?: 0} 🪙", fontSize = 16.sp)
        Spacer(modifier = Modifier.height(6.dp))
        Text("VIP Level: ${userProfile?.vipLevel ?: 0}", fontSize = 16.sp)
      }
    }
  }
}
