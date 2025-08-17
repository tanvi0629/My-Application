package com.example.myapplication.data


import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        const val DATABASE_NAME = "MealPlanner.db"
        const val DATABASE_VERSION = 1

        const val TABLE_USERS = "users"
        const val COLUMN_USER_ID = "user_id"
        const val COLUMN_EMAIL = "email"
        const val COLUMN_PASSWORD = "password"
        const val COLUMN_NAME = "name"
        const val COLUMN_WEIGHT = "weight"
        const val COLUMN_HEIGHT = "height"
        const val COLUMN_AGE = "age"
        const val COLUMN_GENDER = "gender"
        const val COLUMN_ACTIVITY = "activity_level"
        const val COLUMN_ALLERGIES = "allergies"
        const val COLUMN_DIETARY_PREFS = "dietary_preferences"
        const val COLUMN_CONDITIONS = "conditions"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createUsersTable = """
            CREATE TABLE $TABLE_USERS (
                $COLUMN_USER_ID TEXT PRIMARY KEY,
                $COLUMN_EMAIL TEXT UNIQUE NOT NULL,
                $COLUMN_PASSWORD TEXT NOT NULL,
                $COLUMN_NAME TEXT NOT NULL,
                $COLUMN_WEIGHT REAL,
                $COLUMN_HEIGHT REAL,
                $COLUMN_AGE INTEGER,
                $COLUMN_GENDER TEXT,
                $COLUMN_ACTIVITY TEXT,
                $COLUMN_ALLERGIES TEXT,
                $COLUMN_DIETARY_PREFS TEXT,
                $COLUMN_CONDITIONS TEXT
            )
        """.trimIndent()

        db.execSQL(createUsersTable)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_USERS")
        onCreate(db)
    }

    fun insertUser(user: User, password: String): Boolean {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_USER_ID, user.userId)
            put(COLUMN_EMAIL, user.email)
            put(COLUMN_PASSWORD, password)
            put(COLUMN_NAME, user.name)
            put(COLUMN_WEIGHT, user.bodyWeight)
            put(COLUMN_HEIGHT, user.height)
            put(COLUMN_AGE, user.age)
            put(COLUMN_GENDER, user.gender)
            put(COLUMN_ACTIVITY, user.activityLevel)
            put(COLUMN_ALLERGIES, user.allergies.joinToString(","))
            put(COLUMN_DIETARY_PREFS, user.dietaryPreferences.joinToString(","))
            put(COLUMN_CONDITIONS, user.preExistingConditions.joinToString(","))
        }

        val result = db.insert(TABLE_USERS, null, values)
        db.close()
        return result != -1L
    }

    fun validateUser(email: String, password: String): User? {
        val db = readableDatabase
        val cursor = db.query(
            TABLE_USERS,
            null,
            "$COLUMN_EMAIL = ? AND $COLUMN_PASSWORD = ?",
            arrayOf(email, password),
            null, null, null
        )

        var user: User? = null
        if (cursor.moveToFirst()) {
            user = User(
                userId = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USER_ID)),
                email = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_EMAIL)),
                name = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAME)),
                bodyWeight = cursor.getFloat(cursor.getColumnIndexOrThrow(COLUMN_WEIGHT)),
                height = cursor.getFloat(cursor.getColumnIndexOrThrow(COLUMN_HEIGHT)),
                age = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_AGE)),
                gender = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_GENDER)),
                activityLevel = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ACTIVITY)),
                allergies = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ALLERGIES))
                    .split(",").filter { it.isNotEmpty() },
                dietaryPreferences = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DIETARY_PREFS))
                    .split(",").filter { it.isNotEmpty() },
                preExistingConditions = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CONDITIONS))
                    .split(",").filter { it.isNotEmpty() }
            )
        }
        cursor.close()
        db.close()
        return user
    }
}