package com.example.myapplication.data.remote.firebase

import android.net.Uri
import com.google.firebase.storage.FirebaseStorage
import com.google.firebase.storage.StorageReference
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class StorageService @Inject constructor(
    private val storage: FirebaseStorage
) {

    suspend fun uploadImage(uri: Uri, path: String): String {
        return try {
            val ref = storage.reference.child(path)
            val uploadTask = ref.putFile(uri).await()
            val downloadUrl = uploadTask.storage.downloadUrl.await()
            downloadUrl.toString()
        } catch (e: Exception) {
            throw Exception("Failed to upload image: ${e.message}")
        }
    }

    suspend fun deleteImage(path: String): Boolean {
        return try {
            storage.reference.child(path).delete().await()
            true
        } catch (e: Exception) {
            false
        }
    }

    suspend fun getImageUrl(path: String): String? {
        return try {
            storage.reference.child(path).downloadUrl.await().toString()
        } catch (e: Exception) {
            null
        }
    }

    private fun getImageReference(path: String): StorageReference {
        return storage.reference.child("images/$path")
    }
}
