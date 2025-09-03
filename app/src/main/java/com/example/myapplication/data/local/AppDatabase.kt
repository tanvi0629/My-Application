package com.example.myapplication.data.local

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import android.content.Context
import androidx.room.TypeConverter
import com.example.myapplication.data.local.dao.MealPlanDao
import com.example.myapplication.data.local.dao.RecipeDao
import com.example.myapplication.data.local.dao.UserDao
import com.example.myapplication.data.local.entities.MealPlanEntity
import com.example.myapplication.data.local.entities.RecipeEntity
import com.example.myapplication.data.local.entities.UserEntity
import java.util.Date

@Database(
    entities = [
        UserEntity::class,
        MealPlanEntity::class,
        RecipeEntity::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class) // Only keep if you have type converters
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun mealPlanDao(): MealPlanDao
    abstract fun recipeDao(): RecipeDao

    companion object {
        const val DATABASE_NAME = "meal_planner_db"
    }
}

class Converters {

    @TypeConverter
    fun fromTimestamp(value: Long?): Date? = value?.let { Date(it) }

    @TypeConverter
    fun dateToTimestamp(date: Date?): Long? = date?.time
}
