package com.example.model

data class UserProfile(
  val uid: String = "",
  val displayName: String = "Player",
  val email: String = "",
  val photoUrl: String = "",
  val chips: Long = 5000L,
  val vipLevel: Int = 0,
  val wins: Int = 0,
  val losses: Int = 0,
  val createdAt: Long = System.currentTimeMillis()
)

data class Meld(
  val meldId: String = java.util.UUID.randomUUID().toString(),
  val ownerId: String = "",
  val cards: List<Card> = emptyList(),
  val isSet: Boolean = true // true if same rank, false if straight
)

data class PlayerState(
  val playerId: String = "",
  val displayName: String = "",
  val photoUrl: String = "",
  val handCards: List<Card> = emptyList(),
  val melds: List<Meld> = emptyList(),
  val score: Int = 0,
  val isMyTurn: Boolean = false,
  val isReady: Boolean = false
)

data class GameRoom(
  val roomId: String = "",
  val name: String = "Dummy Room",
  val hostId: String = "",
  val status: String = "WAITING", // WAITING, PLAYING, FINISHED
  val players: List<PlayerState> = emptyList(),
  val deck: List<Card> = emptyList(),
  val discardPile: List<Card> = emptyList(),
  val currentTurnPlayerId: String = "",
  val potChips: Long = 1000L
)

data class ChatMessage(
  val messageId: String = "",
  val senderId: String = "",
  val senderName: String = "",
  val text: String = "",
  val timestamp: Long = System.currentTimeMillis()
)

data class LeaderboardEntry(
  val userId: String = "",
  val displayName: String = "",
  val photoUrl: String = "",
  val chips: Long = 0L,
  val wins: Int = 0,
  val vipLevel: Int = 0
)
