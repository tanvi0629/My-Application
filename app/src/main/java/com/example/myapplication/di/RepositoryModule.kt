package com.example.myapplication.di

import com.example.myapplication.data.local.dao.MealPlanDao
import com.example.myapplication.data.local.dao.RecipeDao
import com.example.myapplication.data.local.dao.UserDao
import com.example.myapplication.data.remote.api.ApiService
import com.example.myapplication.data.remote.firebase.FirebaseAuthService
import com.example.myapplication.data.remote.firebase.FirestoreService
import com.example.myapplication.data.remote.firebase.StorageService
import com.example.myapplication.data.repository.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideAuthRepository(
        firebaseAuthService: FirebaseAuthService,
        firestoreService: FirestoreService,
        userDao: UserDao
    ): AuthRepository = AuthRepository(firebaseAuthService, firestoreService, userDao)

    @Provides
    @Singleton
    fun provideMealPlanRepository(
        mealPlanDao: MealPlanDao,
        firestoreService: FirestoreService
    ): MealPlanRepository = MealPlanRepository(mealPlanDao, firestoreService)

    @Provides
    @Singleton
    fun provideRecipeRepository(
        recipeDao: RecipeDao,
        firestoreService: FirestoreService,
        apiService: ApiService
    ): RecipeRepository = RecipeRepository(recipeDao, firestoreService, apiService)

    @Provides
    @Singleton
    fun provideUserRepository(
        userDao: UserDao,
        firestoreService: FirestoreService,
        storageService: StorageService
    ): UserRepository = UserRepository(userDao, firestoreService)

    @Provides
    @Singleton
    fun provideChatRepository(
        firestoreService: FirestoreService,
        apiService: ApiService
    ): ChatRepository = ChatRepository(firestoreService, apiService)
}
