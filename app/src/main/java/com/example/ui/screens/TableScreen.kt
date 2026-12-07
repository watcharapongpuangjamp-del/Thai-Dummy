package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.Card
import com.example.model.GameRoom
import com.example.model.Rank
import com.example.model.Suit
import com.example.ui.theme.CasinoGreen
import com.example.ui.theme.CasinoGreenDark
import com.example.ui.theme.GoldPrimary
import com.example.viewmodel.GameViewModel
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TableScreen(viewModel: GameViewModel, onBack: () -> Unit) {
  val currentRoom by viewModel.currentRoom.collectAsState()
  val userProfile by viewModel.userProfile.collectAsState()
  val messages by viewModel.messages.collectAsState()
  var showChatDrawer by remember { mutableStateOf(false) }
  var showTutorial by remember { mutableStateOf(false) }
  var showAiHint by remember { mutableStateOf(false) }
  var chatInput by remember { mutableStateOf("") }
  var selectedCardId by remember { mutableStateOf<String?>(null) }
  var isMyTurn by remember { mutableStateOf(true) }
  var timeLeft by remember { mutableStateOf(30) }

  var autoPlayMessage by remember { mutableStateOf<String?>(null) }

  // Turn Timer countdown effect
  LaunchedEffect(isMyTurn) {
    timeLeft = 30
    while (timeLeft > 0) {
      delay(1000L)
      timeLeft--
    }
    // Time's up! Trigger Auto-Play AI takeover for continuity
    autoPlayMessage = "⚠️ หมดเวลา! ระบบ AI ช่วยเล่นอัตโนมัติได้ดำเนินการแทนคุณแล้ว"
    isMyTurn = !isMyTurn
  }

  val sampleHand = remember {
    listOf(
      Card(suit = Suit.SPADES, rank = Rank.ACE),
      Card(suit = Suit.SPADES, rank = Rank.TWO),
      Card(suit = Suit.SPADES, rank = Rank.THREE),
      Card(suit = Suit.HEARTS, rank = Rank.QUEEN),
      Card(suit = Suit.CLUBS, rank = Rank.SEVEN),
      Card(suit = Suit.DIAMONDS, rank = Rank.TEN),
      Card(suit = Suit.HEARTS, rank = Rank.KING)
    )
  }

  Scaffold(
    topBar = {
      TopAppBar(
        title = { Text(currentRoom?.name ?: "Thai Dummy VIP Table", color = GoldPrimary, fontWeight = FontWeight.Bold) },
        navigationIcon = {
          IconButton(onClick = onBack) {
            Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = GoldPrimary)
          }
        },
        actions = {
          IconButton(onClick = { showTutorial = true }) {
            Icon(Icons.Default.SportsEsports, contentDescription = "Rules & Tutorial", tint = GoldPrimary)
          }
          IconButton(onClick = { showAiHint = true }) {
            Icon(Icons.Default.SmartToy, contentDescription = "AI Move Helper", tint = GoldPrimary)
          }
          IconButton(onClick = { showChatDrawer = !showChatDrawer }) {
            Icon(Icons.Default.Chat, contentDescription = "Chat", tint = GoldPrimary)
          }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = CasinoGreenDark)
      )
    }
  ) { paddingValues ->
    Box(
      modifier = Modifier
        .fillMaxSize()
        .padding(paddingValues)
        .background(Color(0xFF2A1508)) // Real wood table outer border frame
        .padding(16.dp)
    ) {
      // Realistic Casino Table Felt Surface with Wood Rim
      Box(
        modifier = Modifier
          .fillMaxSize()
          .shadow(16.dp, RoundedCornerShape(32.dp))
          .background(
            Brush.radialGradient(
              colors = listOf(Color(0xFF145A32), Color(0xFF0B4619), Color(0xFF062A0E)),
              radius = 1000f
            ),
            RoundedCornerShape(32.dp)
          )
          .border(6.dp, Color(0xFF4E342E), RoundedCornerShape(32.dp)) // Polished wood rim
          .border(2.dp, GoldPrimary.copy(alpha = 0.6f), RoundedCornerShape(32.dp)),
        contentAlignment = Alignment.Center
      ) {
        Column(
          modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
          verticalArrangement = Arrangement.SpaceBetween,
          horizontalAlignment = Alignment.CenterHorizontally
        ) {
          // Top Section: Opponent & Turn Indicator
          Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              OpponentAvatar(name = "AI Bot Pro", chips = 8500L, isTurn = !isMyTurn)
              
              // Turn Timer & Banner
              Surface(
                shape = RoundedCornerShape(20.dp),
                color = Color(0x99000000),
                border = BorderStroke(1.dp, if (isMyTurn) Color(0xFF00E676) else GoldPrimary)
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                  Box(
                    modifier = Modifier
                      .size(12.dp)
                      .background(if (isMyTurn) Color(0xFF00E676) else Color(0xFFFF9800), CircleShape)
                  )
                  Text(
                    text = if (isMyTurn) "🟢 Your Turn ($timeLeft s)" else "⏳ AI Bot's Turn ($timeLeft s)",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                  )
                }
              }

              OpponentAvatar(name = "ThaiMaster", chips = 15400L, isTurn = false)
            }
            Spacer(modifier = Modifier.height(4.dp))
            LinearProgressIndicator(
              progress = { timeLeft / 30f },
              modifier = Modifier.width(160.dp).height(4.dp),
              color = if (isMyTurn) Color(0xFF00E676) else GoldPrimary,
              trackColor = Color.DarkGray
            )
          }

          // Center Table (Deck & Discard Pile with Casino Inlay)
          Box(
            modifier = Modifier
              .size(width = 260.dp, height = 140.dp)
              .shadow(12.dp, RoundedCornerShape(28.dp))
              .background(Color(0xFF0D3319).copy(alpha = 0.9f), RoundedCornerShape(28.dp))
              .border(2.dp, GoldPrimary, RoundedCornerShape(28.dp)),
            contentAlignment = Alignment.Center
          ) {
            Row(
              horizontalArrangement = Arrangement.spacedBy(28.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Column(horizontalAlignment = Alignment.CenterHorizontally) {
                CardView(card = Card(suit = Suit.SPADES, rank = Rank.QUEEN, isFaceUp = false), isSelected = false) {}
                Spacer(modifier = Modifier.height(4.dp))
                Text("Deck (38)", fontSize = 11.sp, color = GoldPrimary, fontWeight = FontWeight.Bold)
              }
              Column(horizontalAlignment = Alignment.CenterHorizontally) {
                CardView(card = Card(suit = Suit.DIAMONDS, rank = Rank.JACK, isFaceUp = true), isSelected = false) {}
                Spacer(modifier = Modifier.height(4.dp))
                Text("Discard Pile", fontSize = 11.sp, color = GoldPrimary, fontWeight = FontWeight.Bold)
              }
            }
          }

          // My Hand Section & Controls
          Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Row(
              horizontalArrangement = Arrangement.spacedBy(12.dp),
              modifier = Modifier.padding(bottom = 12.dp)
            ) {
              Button(
                onClick = { isMyTurn = !isMyTurn },
                enabled = isMyTurn,
                colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary, contentColor = Color.Black),
                shape = RoundedCornerShape(12.dp)
              ) {
                Text("จั่ว (Draw)", fontWeight = FontWeight.Bold)
              }
              Button(
                onClick = { isMyTurn = !isMyTurn },
                enabled = isMyTurn,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F), contentColor = Color.White),
                shape = RoundedCornerShape(12.dp)
              ) {
                Text("ทิ้ง (Discard)", fontWeight = FontWeight.Bold)
              }
              Button(
                onClick = { /* Knock */ },
                enabled = isMyTurn,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00E676), contentColor = Color.Black),
                shape = RoundedCornerShape(12.dp)
              ) {
                Text("น็อค (Knock)", fontWeight = FontWeight.Bold)
              }
            }

            // Player Hand Cards
            LazyRow(
              horizontalArrangement = Arrangement.spacedBy((-16).dp),
              modifier = Modifier.fillMaxWidth().padding(bottom = 4.dp)
            ) {
              items(sampleHand) { card ->
                val isSelected = selectedCardId == card.id
                CardView(card = card, isSelected = isSelected) {
                  selectedCardId = if (isSelected) null else card.id
                }
              }
            }
          }
        }
      }

      val currentMsg = autoPlayMessage
      if (currentMsg != null) {
        Snackbar(
          modifier = Modifier
            .align(Alignment.TopCenter)
            .padding(16.dp),
          containerColor = Color(0xFF1E1E1E),
          contentColor = Color.White,
          action = {
            TextButton(onClick = { autoPlayMessage = null }) {
              Text("OK", color = GoldPrimary, fontWeight = FontWeight.Bold)
            }
          }
        ) {
          Text(currentMsg)
        }
      }

      // Chat Drawer Overlay
      AnimatedVisibility(
        visible = showChatDrawer,
        enter = slideInHorizontally(initialOffsetX = { it }) + fadeIn(),
        exit = slideOutHorizontally(targetOffsetX = { it }) + fadeOut(),
        modifier = Modifier.align(Alignment.CenterEnd)
      ) {
        Box(
          modifier = Modifier
            .width(320.dp)
            .fillMaxHeight()
            .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.95f))
            .padding(16.dp)
        ) {
          Column(modifier = Modifier.fillMaxSize()) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Text("Live Game Chat", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = GoldPrimary)
              IconButton(onClick = { showChatDrawer = false }) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Close Chat", tint = MaterialTheme.colorScheme.onSurface)
              }
            }
            Spacer(modifier = Modifier.height(12.dp))
            LazyColumn(
              modifier = Modifier.weight(1f),
              verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
              items(messages) { msg ->
                Card(
                  shape = RoundedCornerShape(8.dp),
                  colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                  Column(modifier = Modifier.padding(8.dp)) {
                    Text(msg.senderName, fontSize = 11.sp, color = GoldPrimary, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(msg.text, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface)
                  }
                }
              }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
              OutlinedTextField(
                value = chatInput,
                onValueChange = { chatInput = it },
                placeholder = { Text("Type message...") },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(12.dp)
              )
              Spacer(modifier = Modifier.width(8.dp))
              Button(
                onClick = {
                  viewModel.sendMessage(chatInput)
                  chatInput = ""
                },
                colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary, contentColor = Color.Black),
                shape = RoundedCornerShape(12.dp)
              ) {
                Text("Send", fontWeight = FontWeight.Bold)
              }
            }
          }
        }
      }

      if (showTutorial) {
        TutorialDialog(onDismiss = { showTutorial = false })
      }

      if (showAiHint) {
        AiHintDialog(onDismiss = { showAiHint = false })
      }
    }
  }
}

@Composable
fun CardView(card: Card, isSelected: Boolean, onClick: () -> Unit) {
  val elevation by animateDpAsState(targetValue = if (isSelected) 16.dp else 4.dp, label = "elevation")
  val offsetY by animateDpAsState(targetValue = if (isSelected) (-24).dp else 0.dp, label = "offsetY")

  Card(
    shape = RoundedCornerShape(12.dp),
    colors = CardDefaults.cardColors(containerColor = if (card.isFaceUp) Color(0xFFFAFAFA) else Color(0xFF1565C0)),
    elevation = CardDefaults.cardElevation(defaultElevation = elevation),
    modifier = Modifier
      .width(70.dp)
      .height(105.dp)
      .offset(y = offsetY)
      .border(
        width = if (isSelected) 2.5.dp else 1.dp,
        color = if (isSelected) GoldPrimary else Color.LightGray,
        shape = RoundedCornerShape(12.dp)
      )
      .clickable { onClick() }
  ) {
    Box(modifier = Modifier.fillMaxSize().padding(8.dp)) {
      if (card.isFaceUp) {
        val color = if (card.suit.isRed) Color(0xFFD32F2F) else Color(0xFF212121)
        Text(
          text = "${card.rank.rankName}\n${card.suit.symbol}",
          color = color,
          fontWeight = FontWeight.Bold,
          fontSize = 18.sp,
          modifier = Modifier.align(Alignment.TopStart)
        )
        Text(
          text = "${card.rank.rankName}\n${card.suit.symbol}",
          color = color,
          fontWeight = FontWeight.Bold,
          fontSize = 14.sp,
          modifier = Modifier.align(Alignment.BottomEnd)
        )
      } else {
        Box(
          modifier = Modifier
            .fillMaxSize()
            .background(Brush.linearGradient(colors = listOf(Color(0xFF1976D2), Color(0xFF0D47A1)))),
          contentAlignment = Alignment.Center
        ) {
          Text(
            text = "DUMMY",
            color = GoldPrimary,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold
          )
        }
      }
    }
  }
}

@Composable
fun OpponentAvatar(name: String, chips: Long, isTurn: Boolean) {
  Column(horizontalAlignment = Alignment.CenterHorizontally) {
    Box(
      modifier = Modifier
        .size(60.dp)
        .border(
          width = if (isTurn) 3.dp else 1.dp,
          color = if (isTurn) Color(0xFF00E676) else Color.Transparent,
          shape = CircleShape
        )
        .padding(4.dp)
    ) {
      Surface(
        shape = CircleShape,
        color = Color(0xFF143822),
        modifier = Modifier.fillMaxSize()
      ) {
        Box(contentAlignment = Alignment.Center) {
          Text(name.take(2).uppercase(), color = GoldPrimary, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }
      }
    }
    Spacer(modifier = Modifier.height(4.dp))
    Text(name, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Medium)
    Text("$chips 🪙", color = GoldPrimary, fontSize = 11.sp, fontWeight = FontWeight.Bold)
  }
}
