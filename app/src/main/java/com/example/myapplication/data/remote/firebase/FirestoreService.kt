package com.example.myapplication.data.remote.firebase

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FirestoreService @Inject constructor(
    private val firestore: FirebaseFirestore
) {

    suspend fun <T> saveDocument(
        collection: String,
        documentId: String,
        data: T
    ): Result<Unit> {
        return try {
            firestore.collection(collection)
                .document(documentId)
                .set(data as Any)
                .await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun <T> getDocument(
        collection: String,
        documentId: String,
        clazz: Class<T>
    ): Result<T?> {
        return try {
            val document = firestore.collection(collection)
                .document(documentId)
                .get()
                .await()

            if (document.exists()) {
                val data = document.toObject(clazz)
                Result.success(data)
            } else {
                Result.success(null)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun <T> getDocumentFlow(
        collection: String,
        documentId: String,
        clazz: Class<T>
    ): Flow<T?> = callbackFlow {
        val listener = firestore.collection(collection)
            .document(documentId)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }

                val data = if (snapshot?.exists() == true) {
                    snapshot.toObject(clazz)
                } else {
                    null
                }
                trySend(data)
            }

        awaitClose { listener.remove() }
    }

    suspend fun <T> getCollection(
        collection: String,
        clazz: Class<T>
    ): Result<List<T>> {
        return try {
            val querySnapshot = firestore.collection(collection)
                .get()
                .await()

            val data = querySnapshot.documents.mapNotNull {
                it.toObject(clazz)
            }
            Result.success(data)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun <T> getCollectionFlow(
        collection: String,
        clazz: Class<T>
    ): Flow<List<T>> = callbackFlow {
        val listener = firestore.collection(collection)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }

                val data = snapshot?.documents?.mapNotNull {
                    it.toObject(clazz)
                } ?: emptyList()
                trySend(data)
            }

        awaitClose { listener.remove() }
    }

    suspend fun deleteDocument(
        collection: String,
        documentId: String
    ): Result<Unit> {
        return try {
            firestore.collection(collection)
                .document(documentId)
                .delete()
                .await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun <T> queryCollection(
        collection: String,
        field: String,
        value: Any,
        clazz: Class<T>
    ): Result<List<T>> {
        return try {
            val querySnapshot = firestore.collection(collection)
                .whereEqualTo(field, value)
                .get()
                .await()

            val data = querySnapshot.documents.mapNotNull {
                it.toObject(clazz)
            }
            Result.success(data)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}