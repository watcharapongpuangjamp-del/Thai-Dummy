package com.example.data

import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import com.example.model.GameRoom
import com.example.model.LeaderboardEntry
import com.example.model.PlayerState
import com.example.model.UserProfile
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class GameRepository {
  private val db = Firebase.firestore

  fun observeRooms(): Flow<List<GameRoom>> = callbackFlow {
    val listener = db.collection("rooms")
      .addSnapshotListener { snapshot, error ->
        if (error != null) {
          close(error)
          return@addSnapshotListener
        }
        val rooms = snapshot?.documents?.mapNotNull { doc ->
          doc.toObject(GameRoom::class.java)?.copy(roomId = doc.id)
        } ?: emptyList()
        trySend(rooms)
      }
    awaitClose { listener.remove() }
  }

  suspend fun createRoom(roomName: String, hostProfile: UserProfile): String {
    val roomId = db.collection("rooms").document().id
    val hostPlayer = PlayerState(
      playerId = hostProfile.uid,
      displayName = hostProfile.displayName,
      photoUrl = hostProfile.photoUrl,
      isReady = true
    )
    val room = GameRoom(
      roomId = roomId,
      name = roomName,
      hostId = hostProfile.uid,
      status = "WAITING",
      players = listOf(hostPlayer),
      potChips = 1000L
    )
    db.collection("rooms").document(roomId).set(room).await()
    return roomId
  }

  suspend fun joinRoom(roomId: String, userProfile: UserProfile) {
    val docRef = db.collection("rooms").document(roomId)
    db.runTransaction { transaction ->
      val snapshot = transaction.get(docRef)
      val room = snapshot.toObject(GameRoom::class.java) ?: return@runTransaction
      if (room.players.any { it.playerId == userProfile.uid }) return@runTransaction
      val newPlayer = PlayerState(
        playerId = userProfile.uid,
        displayName = userProfile.displayName,
        photoUrl = userProfile.photoUrl,
        isReady = false
      )
      val updatedPlayers = room.players + newPlayer
      transaction.update(docRef, "players", updatedPlayers)
    }.await()
  }

  fun observeLeaderboard(): Flow<List<LeaderboardEntry>> = callbackFlow {
    val listener = db.collection("users")
      .orderBy("chips", com.google.firebase.firestore.Query.Direction.DESCENDING)
      .limit(20)
      .addSnapshotListener { snapshot, error ->
        if (error != null) {
          close(error)
          return@addSnapshotListener
        }
        val entries = snapshot?.documents?.mapNotNull { doc ->
          val uid = doc.getString("uid") ?: doc.id
          val name = doc.getString("displayName") ?: "Player"
          val photo = doc.getString("photoUrl") ?: ""
          val chips = doc.getLong("chips") ?: 0L
          val wins = doc.getLong("wins")?.toInt() ?: 0
          val vip = doc.getLong("vipLevel")?.toInt() ?: 0
          LeaderboardEntry(uid, name, photo, chips, wins, vip)
        } ?: emptyList()
        trySend(entries)
      }
    awaitClose { listener.remove() }
  }
}
