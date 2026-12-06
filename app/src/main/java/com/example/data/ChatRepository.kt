package com.example.data

import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import com.example.model.ChatMessage
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class ChatRepository {
  private val db = Firebase.firestore

  fun observeMessages(roomId: String): Flow<List<ChatMessage>> = callbackFlow {
    val listener = db.collection("rooms").document(roomId).collection("messages")
      .orderBy("timestamp")
      .limit(50)
      .addSnapshotListener { snapshot, error ->
        if (error != null) {
          close(error)
          return@addSnapshotListener
        }
        val messages = snapshot?.documents?.mapNotNull { doc ->
          doc.toObject(ChatMessage::class.java)?.copy(messageId = doc.id)
        } ?: emptyList()
        trySend(messages)
      }
    awaitClose { listener.remove() }
  }

  suspend fun sendMessage(roomId: String, senderId: String, senderName: String, text: String) {
    val messageId = db.collection("rooms").document(roomId).collection("messages").document().id
    val message = ChatMessage(
      messageId = messageId,
      senderId = senderId,
      senderName = senderName,
      text = text,
      timestamp = System.currentTimeMillis()
    )
    db.collection("rooms").document(roomId).collection("messages").document(messageId).set(message).await()
  }
}
