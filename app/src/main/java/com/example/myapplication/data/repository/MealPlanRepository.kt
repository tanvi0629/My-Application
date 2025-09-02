package com.example.myapplication.data.repository

import com.example.myapplication.data.local.dao.MealPlanDao
import com.example.myapplication.data.local.entities.toEntity
import com.example.myapplication.data.model.MealPlan
import com.example.myapplication.data.remote.firebase.FirestoreService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MealPlanRepository @Inject constructor(
    private val mealPlanDao: MealPlanDao,
    private val firestoreService: FirestoreService
) {

    fun getMealPlans(userId: String): Flow<List<MealPlan>> {
        return mealPlanDao.getMealPlansByUserId(userId)
            .map { entities -> entities.map { it.toDomain() } }
    }

    fun getMealPlanById(mealPlanId: String): Flow<MealPlan?> {
        return mealPlanDao.getMealPlanById(mealPlanId)
            .map { it?.toDomain() }
    }

    fun getActiveMealPlan(userId: String): Flow<MealPlan?> {
        return mealPlanDao.getActiveMealPlan(userId)
            .map { it?.toDomain() }
    }

    suspend fun saveMealPlan(mealPlan: MealPlan): Result<Unit> {
        return try {
            // Save to local database
            mealPlanDao.insertMealPlan(mealPlan.toEntity())

            // Save to Firestore
            firestoreService.saveDocument("mealPlans", mealPlan.id, mealPlan).fold(
                onSuccess = { Result.success(Unit) },
                onFailure = { Result.failure(it) }
            )
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateMealPlan(mealPlan: MealPlan): Result<Unit> {
        return try {
            mealPlanDao.updateMealPlan(mealPlan.toEntity())
            firestoreService.saveDocument("mealPlans", mealPlan.id, mealPlan).fold(
                onSuccess = { Result.success(Unit) },
                onFailure = { Result.failure(it) }
            )
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deleteMealPlan(mealPlanId: String): Result<Unit> {
        return try {
            mealPlanDao.deleteMealPlanById(mealPlanId)
            firestoreService.deleteDocument("mealPlans", mealPlanId).fold(
                onSuccess = { Result.success(Unit) },
                onFailure = { Result.failure(it) }
            )
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun syncMealPlans(userId: String): Result<Unit> {
        return firestoreService.queryCollection("mealPlans", "userId", userId, MealPlan::class.java)
            .fold(
                onSuccess = { remoteMealPlans ->
                    try {
                        val entities = remoteMealPlans.map { it.toEntity() }
                        entities.forEach { mealPlanDao.insertMealPlan(it) }
                        Result.success(Unit)
                    } catch (e: Exception) {
                        Result.failure(e)
                    }
                },
                onFailure = { Result.failure(it) }
            )
    }
}