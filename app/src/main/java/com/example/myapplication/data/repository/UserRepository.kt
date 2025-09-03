package com.example.myapplication.data.repository

import com.example.myapplication.data.local.dao.UserDao
import com.example.myapplication.data.local.entities.UserEntity
import com.example.myapplication.data.local.entities.toEntity
import com.example.myapplication.data.model.User
import com.example.myapplication.data.remote.firebase.FirestoreService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepository @Inject constructor(
    private val userDao: UserDao,
    private val firestoreService: FirestoreService
) {

    fun getUserById(userId: String): Flow<User?> {
        return userDao.getUserById(userId).map { entity ->
            entity?.toDomain()
        }
    }

    suspend fun updateUser(user: User): Result<Unit> {
        return try {
            // Save locally
            userDao.updateUser(user.toEntity())

            // Sync with Firestore
            firestoreService.saveDocument("users", user.id, user).fold(
                onSuccess = { Result.success(Unit) },
                onFailure = { Result.failure(it) }
            )
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun syncUserData(userId: String): Result<Unit> {
        return firestoreService.getDocument("users", userId, User::class.java)
            .fold(
                onSuccess = { user ->
                    if (user != null) {
                        try {
                            userDao.insertUser(user.toEntity())
                            Result.success(Unit)
                        } catch (e: Exception) {
                            Result.failure(e)
                        }
                    } else {
                        Result.failure(Exception("User not found"))
                    }
                },
                onFailure = { Result.failure(it) }
            )
    }
}
