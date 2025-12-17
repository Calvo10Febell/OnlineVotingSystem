package com.example.onlinevotingsystem

import com.google.firebase.auth.AuthResult
import com.google.firebase.auth.ktx.auth
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.tasks.await // CRITICAL for converting Firebase Tasks to Coroutines
import kotlinx.coroutines.withContext

/**
 * A repository to handle all data operations for Authentication and Voting.
 */
class VotingRepository {

    private val auth = Firebase.auth
    private val firestore = Firebase.firestore
    private val languagesCollection = firestore.collection("languages")
    private val usersCollection = firestore.collection("users")

    // ------------------------------------ AUTHENTICATION METHODS ------------------------------------

    fun isLoggedIn(): Boolean {
        return auth.currentUser != null
    }

    fun logout() {
        auth.signOut()
    }

    /**
     * Registers a new user and creates their Firestore profile.
     */
    suspend fun register(email: String, password: String): Result<AuthResult> = withContext(Dispatchers.IO) {
        return@withContext try {
            val result = auth.createUserWithEmailAndPassword(email, password).await()

            val user = result.user
            if (user != null) {
                val userMap = hashMapOf(
                    "email" to user.email,
                    "hasVoted" to false,
                    "votedLanguageId" to null
                )
                // Create the user document in Firestore
                usersCollection.document(user.uid).set(userMap).await()
            }

            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Logs in an existing user.
     */
    suspend fun login(email: String, password: String): Result<AuthResult> = withContext(Dispatchers.IO) {
        return@withContext try {
            val result = auth.signInWithEmailAndPassword(email, password).await()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // ------------------------------------ VOTING/DATA METHODS ------------------------------------

    // ... (Your other methods like fetchLanguages and castVote will go here)
}