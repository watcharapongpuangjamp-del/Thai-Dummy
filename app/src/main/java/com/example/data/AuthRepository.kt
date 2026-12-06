package com.example.data

import android.content.Context
import android.util.Log
import androidx.credentials.CredentialManager
import androidx.credentials.GetCredentialRequest
import androidx.credentials.exceptions.GetCredentialCancellationException
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.auth
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import com.google.firebase.firestore.FieldValue
import com.example.model.UserProfile
import kotlinx.coroutines.tasks.await

class AuthRepository(private val context: Context) {
  private val auth = Firebase.auth
  private val db = Firebase.firestore

  val currentUser get() = auth.currentUser

  suspend fun signInWithGoogle(credentialManager: CredentialManager, webClientId: String): Result<UserProfile> {
    return try {
      val googleIdOption = GetGoogleIdOption.Builder()
        .setServerClientId(webClientId)
        .setFilterByAuthorizedAccounts(false)
        .build()

      val request = GetCredentialRequest.Builder()
        .addCredentialOption(googleIdOption)
        .build()

      val result = credentialManager.getCredential(context, request)
      val credential = result.credential
      
      val googleIdTokenCredential = GoogleIdTokenCredential.createFrom(credential.data)
      val firebaseCredential = GoogleAuthProvider.getCredential(googleIdTokenCredential.idToken, null)
      
      val authResult = auth.signInWithCredential(firebaseCredential).await()
      val firebaseUser = authResult.user ?: throw Exception("Authentication failed")

      val userProfile = UserProfile(
        uid = firebaseUser.uid,
        displayName = firebaseUser.displayName ?: "DummyPlayer",
        email = firebaseUser.email ?: "",
        photoUrl = firebaseUser.photoUrl?.toString() ?: "",
        chips = 5000L,
        vipLevel = 0,
        createdAt = System.currentTimeMillis()
      )

      // Save or merge user profile in Firestore
      db.collection("users").document(firebaseUser.uid).set(
        mapOf(
          "uid" to userProfile.uid,
          "displayName" to userProfile.displayName,
          "email" to userProfile.email,
          "photoUrl" to userProfile.photoUrl,
          "chips" to FieldValue.increment(0L), // keep existing if present
          "vipLevel" to FieldValue.increment(0L)
        ),
        com.google.firebase.firestore.SetOptions.merge()
      ).await()

      Result.success(userProfile)
    } catch (e: GetCredentialCancellationException) {
      Log.w("Auth", "Sign in cancelled", e)
      Result.failure(e)
    } catch (e: Exception) {
      Log.e("Auth", "Sign in failed", e)
      Result.failure(e)
    }
  }

  fun signOut() {
    auth.signOut()
  }
}
