package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.Card
import com.example.model.GameRoom
import com.example.model.Rank
import com.example.model.Suit
import com.example.ui.theme.CasinoGreen
import com.example.ui.theme.GoldPrimary
import com.example.viewmodel.GameViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TableScreen(viewModel: GameViewModel, onBack: () -> Unit) {
  val currentRoom by viewModel.currentRoom.collectAsState()
  val userProfile by viewModel.userProfile.collectAsState()
  val messages by viewModel.messages.collectAsState()
  var showChatDrawer by remember { mutableStateOf(false) }
  var chatInput by remember { mutableStateOf("") }

  // Sample cards for testing table rendering if room hand is empty
  val sampleHand = remember {
    listOf(
      Card(suit = Suit.SPADES, rank = Rank.ACE),
      Card(suit = Suit.SPADES, rank = Rank.TWO),
      Card(suit = Suit.SPADES, rank = Rank.THREE),
      Card(suit = Suit.HEARTS, rank = Rank.KING),
      Card(suit = Suit.CLUBS, rank = Rank.SEVEN)
    )
  }

  Scaffold(
    topBar = {
      TopAppBar(
        title = { Text(currentRoom?.name ?: "Dummy Table", color = GoldPrimary) },
        navigationIcon = {
          IconButton(onClick = onBack) {
            Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = GoldPrimary)
          }
        },
        actions = {
          IconButton(onClick = { showChatDrawer = !showChatDrawer }) {
            Icon(Icons.Default.Chat, contentDescription = "Chat", tint = GoldPrimary)
          }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = CasinoGreen)
      )
    }
  ) { paddingValues ->
    Box(
      modifier = Modifier
        .fillMaxSize()
        .padding(paddingValues)
        .background(CasinoGreen)
    ) {
      Column(
        modifier = Modifier
          .fillMaxSize()
          .padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
      ) {
        // Opponents Section
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceEvenly
        ) {
          OpponentAvatar(name = "Bot Pro", chips = 4500L)
          OpponentAvatar(name = "ThaiMaster", chips = 12000L)
        }

        // Center Table (Deck & Discard Pile)
        Row(
          horizontalArrangement = Arrangement.spacedBy(24.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          CardView(card = Card(suit = Suit.SPADES, rank = Rank.QUEEN, isFaceUp = false))
          CardView(card = Card(suit = Suit.DIAMONDS, rank = Rank.JACK, isFaceUp = true))
        }

        // My Hand Section
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
          Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(bottom = 12.dp)
          ) {
            Button(onClick = { /* Draw card action */ }, colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary, contentColor = Color.Black)) {
              Text("จั่ว (Draw)")
            }
            Button(onClick = { /* Discard card action */ }, colors = ButtonDefaults.buttonColors(containerColor = Color.Red, contentColor = Color.White)) {
              Text("ทิ้ง (Discard)")
            }
            Button(onClick = { /* Knock action */ }, colors = ButtonDefaults.buttonColors(containerColor = Color.Cyan, contentColor = Color.Black)) {
              Text("น็อค (Knock)")
            }
          }

          LazyRow(
            horizontalArrangement = Arrangement.spacedBy((-20).dp),
            modifier = Modifier.fillMaxWidth()
          ) {
            items(sampleHand) { card ->
              CardView(card = card)
            }
          }
        }
      }

      if (showChatDrawer) {
        Box(
          modifier = Modifier
            .align(Alignment.CenterEnd)
            .width(300.dp)
            .fillMaxHeight()
            .background(MaterialTheme.colorScheme.surface)
            .padding(16.dp)
        ) {
          Column(modifier = Modifier.fillMaxSize()) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Text("Game Chat", fontWeight = FontWeight.Bold, fontSize = 16.sp)
              IconButton(onClick = { showChatDrawer = false }) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Close Chat")
              }
            }
            Spacer(modifier = Modifier.height(8.dp))
            LazyColumn(
              modifier = Modifier.weight(1f),
              verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
              items(messages) { msg ->
                Column {
                  Text("${msg.senderName}:", fontSize = 12.sp, color = GoldPrimary, fontWeight = FontWeight.Bold)
                  Text(msg.text, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface)
                }
              }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth()) {
              OutlinedTextField(
                value = chatInput,
                onValueChange = { chatInput = it },
                placeholder = { Text("Say something...") },
                modifier = Modifier.weight(1f)
              )
              Button(
                onClick = {
                  viewModel.sendMessage(chatInput)
                  chatInput = ""
                },
                colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary, contentColor = Color.Black)
              ) {
                Text("Send")
              }
            }
          }
        }
      }
    }
  }
}

@Composable
fun CardView(card: Card) {
  Card(
    shape = RoundedCornerShape(8.dp),
    colors = CardDefaults.cardColors(containerColor = if (card.isFaceUp) Color.White else Color(0xFF1976D2)),
    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
    modifier = Modifier
      .width(60.dp)
      .height(90.dp)
      .border(1.dp, Color.Gray, RoundedCornerShape(8.dp))
  ) {
    Box(modifier = Modifier.fillMaxSize().padding(6.dp)) {
      if (card.isFaceUp) {
        val color = if (card.suit.isRed) Color.Red else Color.Black
        Text(
          text = "${card.rank.rankName}\n${card.suit.symbol}",
          color = color,
          fontWeight = FontWeight.Bold,
          fontSize = 16.sp,
          modifier = Modifier.align(Alignment.TopStart)
        )
      } else {
        Text(
          text = "DUMMY",
          color = Color.White,
          fontSize = 10.sp,
          fontWeight = FontWeight.Bold,
          modifier = Modifier.align(Alignment.Center)
        )
      }
    }
  }
}

@Composable
fun OpponentAvatar(name: String, chips: Long) {
  Column(horizontalAlignment = Alignment.CenterHorizontally) {
    Surface(
      shape = RoundedCornerShape(24.dp),
      color = Color(0xFF1C3A27),
      modifier = Modifier.size(50.dp)
    ) {
      Box(contentAlignment = Alignment.Center) {
        Text(name.take(2).uppercase(), color = GoldPrimary, fontWeight = FontWeight.Bold)
      }
    }
    Spacer(modifier = Modifier.height(4.dp))
    Text(name, color = Color.White, fontSize = 12.sp)
    Text("$chips chips", color = GoldPrimary, fontSize = 10.sp)
  }
}
