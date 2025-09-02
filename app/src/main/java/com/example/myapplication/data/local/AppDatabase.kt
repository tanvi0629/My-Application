package com.example.myapplication.data.local

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import android.content.Context
import com.example.myapplication.data.local.dao.MealPlanDao
import com.example.myapplication.data.local.dao.RecipeDao
import com.example.myapplication.data.local.dao.UserDao
import com.example.myapplication.data.local.entities.MealPlanEntity
import com.example.myapplication.data.local.entities.RecipeEntity
import com.example.myapplication.data.local.entities.UserEntity

//@Database(
//    entities = [UserEntity::class, MealPlanEntity::class, RecipeEntity::class],
//    version = 1,
//    exportSchema = false
//)
//abstract class AppDatabase : RoomDatabase() {
//    abstract fun userDao(): UserDao
//    abstract fun mealPlanDao(): MealPlanDao
//    abstract fun recipeDao(): RecipeDao
//
//    companion object {
//        @Volatile
//        private var INSTANCE: AppDatabase? = null
//
//        fun getDatabase(context: Context): AppDatabase {
//            return INSTANCE ?: synchronized(this) {
//                val instance = Room.databaseBuilder(
//                    context.applicationContext,
//                    AppDatabase::class.java,
//                    "meal_planner_database"
//                ).build()
//                INSTANCE = instance
//                instance
//            }
//        }
//    }
//}
@Database(
    entities = [
        UserEntity::class,
        MealPlanEntity::class,
        RecipeEntity::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun mealPlanDao(): MealPlanDao
    abstract fun recipeDao(): RecipeDao

    companion object {
        const val DATABASE_NAME = "meal_planner_db"
    }
}

class Converters {
    // Add type converters for complex data types if needed
}