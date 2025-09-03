package com.example.myapplication.data.repository

import com.example.myapplication.data.local.dao.UserDao
import com.example.myapplication.data.local.entities.toEntity
import com.example.myapplication.data.model.User
import com.example.myapplication.data.remote.firebase.FirebaseAuthService
import com.example.myapplication.data.remote.firebase.FirestoreService
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.map

@Singleton
class AuthRepository @Inject constructor(
    private val authService: FirebaseAuthService,
    private val firestoreService: FirestoreService,
    private val userDao: UserDao
) {

    val currentUser: FirebaseUser?
        get() = authService.currentUser

    val authStateFlow: Flow<FirebaseUser?> = authService.authStateFlow

    // Sign in with email & password
    suspend fun signInWithEmail(email: String, password: String): Result<User> {
        return authService.signInWithEmail(email, password).fold(
            onSuccess = { firebaseUser ->
                getUserProfile(firebaseUser.uid).fold(
                    onSuccess = { user ->
                        user?.let {
                            userDao.insertUser(it.toEntity())
                            Result.success(it)
                        } ?: Result.failure(Exception("User profile not found"))
                    },
                    onFailure = { Result.failure(it) }
                )
            },
            onFailure = { Result.failure(it) }
        )
    }

    // Sign up with email & password
    suspend fun signUpWithEmail(
        email: String,
        password: String,
        displayName: String
    ): Result<User> {
        return authService.signUpWithEmail(email, password).fold(
            onSuccess = { firebaseUser ->
                val user = User(
                    id = firebaseUser.uid,
                    email = firebaseUser.email ?: email,
                    displayName = displayName,
                    photoUrl = firebaseUser.photoUrl?.toString() ?: ""
                )
                saveUserProfile(user).fold(
                    onSuccess = {
                        userDao.insertUser(user.toEntity())
                        Result.success(user)
                    },
                    onFailure = { Result.failure(it) }
                )
            },
            onFailure = { Result.failure(it) }
        )
    }

    // Sign in with Google
    suspend fun signInWithGoogle(idToken: String): Result<User> {
        return authService.signInWithGoogle(idToken).fold(
            onSuccess = { firebaseUser ->
                val user = User(
                    id = firebaseUser.uid,
                    email = firebaseUser.email ?: "",
                    displayName = firebaseUser.displayName ?: "",
                    photoUrl = firebaseUser.photoUrl?.toString() ?: ""
                )
                saveUserProfile(user).fold(
                    onSuccess = {
                        userDao.insertUser(user.toEntity())
                        Result.success(user)
                    },
                    onFailure = { Result.failure(it) }
                )
            },
            onFailure = { Result.failure(it) }
        )
    }

    // Password reset
    suspend fun sendPasswordResetEmail(email: String): Result<Unit> {
        return authService.sendPasswordResetEmail(email)
    }

    // Sign out
    suspend fun signOut(): Result<Unit> {
        return authService.signOut()
    }

    // Delete account
    suspend fun deleteAccount(): Result<Unit> {
        return currentUser?.let { user ->
            authService.deleteAccount().fold(
                onSuccess = {
                    firestoreService.deleteDocument("users", user.uid)
                    userDao.deleteUserById(user.uid)
                    Result.success(Unit)
                },
                onFailure = { Result.failure(it) }
            )
        } ?: Result.failure(Exception("No user signed in"))
    }

    // Get user profile from Firestore
    private suspend fun getUserProfile(userId: String): Result<User?> {
        return firestoreService.getDocument("users", userId, User::class.java)
    }

    // Save user profile to Firestore
    private suspend fun saveUserProfile(user: User): Result<Unit> {
        return firestoreService.saveDocument("users", user.id, user)
    }

    // Observe user profile changes as Flow
    fun getUserProfileFlow(userId: String): Flow<User?> {
        return firestoreService.getDocumentFlow("users", userId, User::class.java)
            .map { it } // optional mapping if needed
    }
}
