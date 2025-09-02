package com.example.myapplication.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.myapplication.data.model.User
import com.example.myapplication.data.model.UserPreferences

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey
    val id: String,
    val email: String,
    val displayName: String,
    val photoUrl: String,
    val preferences: String, // JSON string
    val createdAt: Long,
    val lastLoginAt: Long
) {
    fun toDomain(): User = User(
        id = id,
        email = email,
        displayName = displayName,
        photoUrl = photoUrl,
        preferences = UserPreferences(), // Parse from JSON
        createdAt = createdAt,
        lastLoginAt = lastLoginAt
    )
}

fun User.toEntity(): UserEntity = UserEntity(
    id = id,
    email = email,
    displayName = displayName,
    photoUrl = photoUrl,
    preferences = "", // Convert to JSON
    createdAt = createdAt,
    lastLoginAt = lastLoginAt
)