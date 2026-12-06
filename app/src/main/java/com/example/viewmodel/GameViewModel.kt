package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.credentials.CredentialManager
import com.example.data.AuthRepository
import com.example.data.ChatRepository
import com.example.data.GameRepository
import com.example.model.ChatMessage
import com.example.model.GameRoom
import com.example.model.LeaderboardEntry
import com.example.model.UserProfile
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class GameViewModel(application: Application) : AndroidViewModel(application) {
  private val authRepository = AuthRepository(application)
  private val gameRepository = GameRepository()
  private val chatRepository = ChatRepository()

  private val _userProfile = MutableStateFlow<UserProfile?>(null)
  val userProfile: StateFlow<UserProfile?> = _userProfile.asStateFlow()

  private val _rooms = MutableStateFlow<List<GameRoom>>(emptyList())
  val rooms: StateFlow<List<GameRoom>> = _rooms.asStateFlow()

  private val _leaderboard = MutableStateFlow<List<LeaderboardEntry>>(emptyList())
  val leaderboard: StateFlow<List<LeaderboardEntry>> = _leaderboard.asStateFlow()

  private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
  val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()

  private val _currentRoom = MutableStateFlow<GameRoom?>(null)
  val currentRoom: StateFlow<GameRoom?> = _currentRoom.asStateFlow()

  private val _isLoading = MutableStateFlow(false)
  val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

  init {
    val firebaseUser = authRepository.currentUser
    if (firebaseUser != null) {
      _userProfile.value = UserProfile(
        uid = firebaseUser.uid,
        displayName = firebaseUser.displayName ?: "Player",
        email = firebaseUser.email ?: "",
        photoUrl = firebaseUser.photoUrl?.toString() ?: "",
        chips = 5000L,
        vipLevel = 1
      )
    }
    loadRooms()
    loadLeaderboard()
  }

  fun signInWithGoogle(credentialManager: CredentialManager, webClientId: String) {
    viewModelScope.launch {
      _isLoading.value = true
      val result = authRepository.signInWithGoogle(credentialManager, webClientId)
      result.onSuccess { profile ->
        _userProfile.value = profile
      }
      _isLoading.value = false
    }
  }

  fun loadRooms() {
    viewModelScope.launch {
      gameRepository.observeRooms()
        .catch { _rooms.value = emptyList() }
        .collect { list -> _rooms.value = list }
    }
  }

  fun loadLeaderboard() {
    viewModelScope.launch {
      gameRepository.observeLeaderboard()
        .catch { _leaderboard.value = emptyList() }
        .collect { list -> _leaderboard.value = list }
    }
  }

  fun createRoom(roomName: String) {
    val profile = _userProfile.value ?: return
    viewModelScope.launch {
      _isLoading.value = true
      try {
        val roomId = gameRepository.createRoom(roomName, profile)
        val room = GameRoom(roomId = roomId, name = roomName, hostId = profile.uid)
        _currentRoom.value = room
        observeChat(roomId)
      } catch (e: Exception) {
        // handle error
      }
      _isLoading.value = false
    }
  }

  fun joinRoom(room: GameRoom) {
    val profile = _userProfile.value ?: return
    viewModelScope.launch {
      _isLoading.value = true
      try {
        gameRepository.joinRoom(room.roomId, profile)
        _currentRoom.value = room
        observeChat(room.roomId)
      } catch (e: Exception) {
        // handle error
      }
      _isLoading.value = false
    }
  }

  fun observeChat(roomId: String) {
    viewModelScope.launch {
      chatRepository.observeMessages(roomId)
        .catch { _messages.value = emptyList() }
        .collect { list -> _messages.value = list }
    }
  }

  fun sendMessage(text: String) {
    val room = _currentRoom.value ?: return
    val profile = _userProfile.value ?: return
    if (text.isBlank()) return
    viewModelScope.launch {
      chatRepository.sendMessage(room.roomId, profile.uid, profile.displayName, text)
    }
  }

  fun addChips(amount: Long) {
    val current = _userProfile.value ?: return
    _userProfile.value = current.copy(chips = current.chips + amount)
  }

  fun upgradeVip() {
    val current = _userProfile.value ?: return
    if (current.chips >= 10000L) {
      _userProfile.value = current.copy(chips = current.chips - 10000L, vipLevel = current.vipLevel + 1)
    }
  }
}
