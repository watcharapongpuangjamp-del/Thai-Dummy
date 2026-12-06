package com.example.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.GoldPrimary
import com.example.viewmodel.GameViewModel

@Composable
fun LeaderboardScreen(viewModel: GameViewModel) {
  val leaderboard by viewModel.leaderboard.collectAsState()

  Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
    Text(
      text = "Global Leaderboard",
      fontSize = 22.sp,
      fontWeight = FontWeight.Bold,
      color = MaterialTheme.colorScheme.onSurface
    )
    Spacer(modifier = Modifier.height(16.dp))

    if (leaderboard.isEmpty()) {
      Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("No leaderboard data yet.", color = Color.Gray)
      }
    } else {
      LazyColumn(
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.fillMaxSize()
      ) {
        itemsIndexed(leaderboard) { index, entry ->
          Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
            modifier = Modifier.fillMaxWidth()
          ) {
            Row(
              modifier = Modifier.padding(16.dp).fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                  text = "#${index + 1}",
                  fontWeight = FontWeight.Bold,
                  fontSize = 18.sp,
                  color = if (index == 0) GoldPrimary else MaterialTheme.colorScheme.onSurface,
                  modifier = Modifier.width(40.dp)
                )
                Column {
                  Text(text = entry.displayName, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                  Text(text = "Wins: ${entry.wins} | VIP ${entry.vipLevel}", fontSize = 12.sp, color = Color.Gray)
                }
              }
              Text(
                text = "${entry.chips} 🪙",
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = GoldPrimary
              )
            }
          }
        }
      }
    }
  }
}
