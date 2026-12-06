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

@Composable
fun TutorialDialog(onDismiss: () -> Unit) {
  AlertDialog(
    onDismissRequest = onDismiss,
    title = { Text("Thai Dummy Rules & Guide", color = GoldPrimary, fontWeight = FontWeight.Bold) },
    text = {
      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("1. Objective: Form melds (straight or set) and minimize remaining penalty points.", fontSize = 14.sp)
        Text("2. Drawing: Draw 1 card from either the Face-Down Deck or the Discard Pile.", fontSize = 14.sp)
        Text("3. Melding (เกิด): Place valid sets (3-4 cards of same rank) or straights (3+ consecutive cards of same suit).", fontSize = 14.sp)
        Text("4. Discarding: Discard 1 card from your hand into the discard pile to end your turn.", fontSize = 14.sp)
        Text("5. Knocking (น็อค): Discard your last card or meld all cards to win with bonus chips!", fontSize = 14.sp)
      }
    },
    confirmButton = {
      Button(onClick = onDismiss, colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary, contentColor = android.graphics.Color.BLACK.let { androidx.compose.ui.graphics.Color(it) })) {
        Text("Got It", fontWeight = FontWeight.Bold)
      }
    },
    shape = RoundedCornerShape(16.dp)
  )
}

@Composable
fun AiHintDialog(onDismiss: () -> Unit) {
  AlertDialog(
    onDismissRequest = onDismiss,
    title = { Text("AI Assistant Move Helper 💡", color = GoldPrimary, fontWeight = FontWeight.Bold) },
    text = {
      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("🤖 AI Analysis:", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = GoldPrimary)
        Text("• Recommended Action: Draw from Face-Down Deck to test for Spades 2.", fontSize = 14.sp)
        Text("• Discard Suggestion: Discard the 7 of Clubs (Lowest penalty risk, no active straight potentials).", fontSize = 14.sp)
        Text("• Strategy Tip: Keep your high-score cards safe unless you are ready to knock.", fontSize = 14.sp)
      }
    },
    confirmButton = {
      Button(onClick = onDismiss, colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary, contentColor = android.graphics.Color.BLACK.let { androidx.compose.ui.graphics.Color(it) })) {
        Text("Thanks AI", fontWeight = FontWeight.Bold)
      }
    },
    shape = RoundedCornerShape(16.dp)
  )
}
