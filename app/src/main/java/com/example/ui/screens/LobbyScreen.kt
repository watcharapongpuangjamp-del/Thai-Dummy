package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.GameRoom
import com.example.model.UserProfile
import com.example.ui.theme.CasinoGreen
import com.example.ui.theme.GoldPrimary
import com.example.viewmodel.GameViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LobbyScreen(viewModel: GameViewModel, onEnterRoom: (GameRoom) -> Unit) {
  val userProfile by viewModel.userProfile.collectAsState()
  val rooms by viewModel.rooms.collectAsState()
  var selectedTab by remember { mutableStateOf(0) }
  var showCreateDialog by remember { mutableStateOf(false) }
  var roomNameInput by remember { mutableStateOf("VIP Room #1") }

  Scaffold(
    topBar = {
      TopAppBar(
        title = { Text("Thai Dummy Lobby", color = GoldPrimary, fontWeight = FontWeight.Bold) },
        actions = {
          userProfile?.let { profile ->
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.padding(end = 12.dp)
            ) {
              Icon(Icons.Default.MonetizationOn, contentDescription = "Chips", tint = GoldPrimary, modifier = Modifier.size(20.dp))
              Spacer(modifier = Modifier.width(4.dp))
              Text("${profile.chips}", color = Color.White, fontWeight = FontWeight.Bold)
              Spacer(modifier = Modifier.width(12.dp))
              Surface(
                color = GoldPrimary,
                shape = CircleShape
              ) {
                Text(
                  text = "VIP ${profile.vipLevel}",
                  color = Color.Black,
                  fontWeight = FontWeight.Bold,
                  fontSize = 12.sp,
                  modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
              }
            }
          }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = CasinoGreen)
      )
    },
    bottomBar = {
      NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
        NavigationBarItem(
          icon = { Icon(Icons.Default.SportsEsports, contentDescription = "Rooms") },
          label = { Text("Lobby") },
          selected = selectedTab == 0,
          onClick = { selectedTab = 0 }
        )
        NavigationBarItem(
          icon = { Icon(Icons.Default.Leaderboard, contentDescription = "Leaderboard") },
          label = { Text("Leaderboard") },
          selected = selectedTab == 1,
          onClick = { selectedTab = 1 }
        )
        NavigationBarItem(
          icon = { Icon(Icons.Default.Store, contentDescription = "Shop") },
          label = { Text("Shop") },
          selected = selectedTab == 2,
          onClick = { selectedTab = 2 }
        )
        NavigationBarItem(
          icon = { Icon(Icons.Default.Person, contentDescription = "Stats") },
          label = { Text("Stats") },
          selected = selectedTab == 3,
          onClick = { selectedTab = 3 }
        )
      }
    },
    floatingActionButton = {
      if (selectedTab == 0) {
        FloatingActionButton(
          onClick = { showCreateDialog = true },
          containerColor = GoldPrimary,
          contentColor = Color.Black
        ) {
          Icon(Icons.Default.Add, contentDescription = "Create Room")
        }
      }
    }
  ) { paddingValues ->
    Box(modifier = Modifier.padding(paddingValues).fillMaxSize()) {
      when (selectedTab) {
        0 -> RoomListSection(
          rooms = rooms,
          onJoin = { room ->
            viewModel.joinRoom(room)
            onEnterRoom(room)
          },
          onStartAi = {
            viewModel.startAiGame()
          }
        )
        1 -> LeaderboardScreen(viewModel)
        2 -> ShopScreen(viewModel)
        3 -> StatsScreen(viewModel)
      }
    }

    if (showCreateDialog) {
      AlertDialog(
        onDismissRequest = { showCreateDialog = false },
        title = { Text("Create Game Room") },
        text = {
          OutlinedTextField(
            value = roomNameInput,
            onValueChange = { roomNameInput = it },
            label = { Text("Room Name") }
          )
        },
        confirmButton = {
          Button(
            onClick = {
              showCreateDialog = false
              viewModel.createRoom(roomNameInput)
            }
          ) {
            Text("Create")
          }
        },
        dismissButton = {
          TextButton(onClick = { showCreateDialog = false }) {
            Text("Cancel")
          }
        }
      )
    }
  }
}

@Composable
fun RoomListSection(rooms: List<GameRoom>, onJoin: (GameRoom) -> Unit, onStartAi: () -> Unit) {
  Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
    Button(
      onClick = onStartAi,
      colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary, contentColor = Color.Black),
      modifier = Modifier.fillMaxWidth().height(50.dp)
    ) {
      Icon(Icons.Default.SmartToy, contentDescription = "AI Bot", modifier = Modifier.size(24.dp))
      Spacer(modifier = Modifier.width(8.dp))
      Text("Play vs AI Bot (Practice Mode)", fontWeight = FontWeight.Bold, fontSize = 16.sp)
    }
    Spacer(modifier = Modifier.height(16.dp))
    Text("Online Multi-Player Rooms", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = MaterialTheme.colorScheme.onSurface)
    Spacer(modifier = Modifier.height(8.dp))

    if (rooms.isEmpty()) {
      Box(modifier = Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
        Text("No active rooms. Tap + to create one!", color = Color.Gray)
      }
    } else {
      LazyColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.weight(1f)
      ) {
        items(rooms) { room ->
          Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
            modifier = Modifier.fillMaxWidth().clickable { onJoin(room) }
          ) {
            Row(
              modifier = Modifier.padding(16.dp).fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Column {
                Text(text = room.name, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = MaterialTheme.colorScheme.onSurface)
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = "Players: ${room.players.size}/4 | Pot: ${room.potChips} chips", fontSize = 14.sp, color = Color.Gray)
              }
              Button(
                onClick = { onJoin(room) },
                colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary, contentColor = Color.Black)
              ) {
                Text("Join")
              }
            }
          }
        }
      }
    }
  }
}
