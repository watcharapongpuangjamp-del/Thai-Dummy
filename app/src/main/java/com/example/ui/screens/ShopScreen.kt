package com.example.ui.screens

import androidx.compose.foundation.layout.*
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
fun ShopScreen(viewModel: GameViewModel) {
  val userProfile by viewModel.userProfile.collectAsState()

  Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
    Text(
      text = "VIP & Chip Shop",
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
        Text("Chip Top-Up Packages", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = GoldPrimary)
        Spacer(modifier = Modifier.height(12.dp))
        Button(
          onClick = { viewModel.addChips(10000L) },
          colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary, contentColor = Color.Black),
          modifier = Modifier.fillMaxWidth()
        ) {
          Text("Get 10,000 Chips (Free Daily)")
        }
        Spacer(modifier = Modifier.height(8.dp))
        Button(
          onClick = { viewModel.addChips(50000L) },
          colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary, contentColor = Color.Black),
          modifier = Modifier.fillMaxWidth()
        ) {
          Text("Get 50,000 Chips (Starter Pack)")
        }
      }
    }

    Spacer(modifier = Modifier.height(16.dp))

    Card(
      shape = RoundedCornerShape(16.dp),
      colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
      modifier = Modifier.fillMaxWidth()
    ) {
      Column(modifier = Modifier.padding(20.dp)) {
        Text("VIP Membership Status", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = GoldPrimary)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Current VIP Level: ${userProfile?.vipLevel ?: 0}", fontSize = 16.sp)
        Spacer(modifier = Modifier.height(12.dp))
        Button(
          onClick = { viewModel.upgradeVip() },
          colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary, contentColor = Color.Black),
          modifier = Modifier.fillMaxWidth()
        ) {
          Text("Upgrade VIP Tier (10,000 Chips)")
        }
      }
    }
  }
}
