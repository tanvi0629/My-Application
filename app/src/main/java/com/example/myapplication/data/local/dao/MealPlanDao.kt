package com.example.myapplication.data.local.dao
import androidx.room.*
import com.example.myapplication.data.local.entities.MealPlanEntity
import kotlinx.coroutines.flow.Flow
@Dao
interface MealPlanDao {
    @Query("SELECT * FROM meal_plans WHERE userId = :userId ORDER BY createdAt DESC")
    fun getMealPlansByUserId(userId: String): Flow<List<MealPlanEntity>>

    @Query("SELECT * FROM meal_plans WHERE id = :mealPlanId")
    fun getMealPlanById(mealPlanId: String): Flow<MealPlanEntity?>

    @Query("SELECT * FROM meal_plans WHERE userId = :userId AND isActive = 1")
    fun getActiveMealPlan(userId: String): Flow<MealPlanEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMealPlan(mealPlan: MealPlanEntity)

    @Update
    suspend fun updateMealPlan(mealPlan: MealPlanEntity)

    @Delete
    suspend fun deleteMealPlan(mealPlan: MealPlanEntity)

    @Query("DELETE FROM meal_plans WHERE id = :mealPlanId")
    suspend fun deleteMealPlanById(mealPlanId: String)
}