package com.example.xuita.di

import android.content.Context
import androidx.room.Room
import com.example.xuita.data.local.TodoDatabase
import com.example.xuita.data.remote.api.TodoApi
import com.example.xuita.data.repository.TodoRepositoryImpl
import com.example.xuita.domain.repository.TodoRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideTodoDatabase(@ApplicationContext context: Context): TodoDatabase {
        return Room.databaseBuilder(
            context,
            TodoDatabase::class.java,
            "todo_db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideTodoDao(database: TodoDatabase) = database.todoDao()

    @Provides
    @Singleton
    fun provideTodoApi(): TodoApi {
        return Retrofit.Builder()
            .baseUrl("http://your-spring-backend-url/") // амените на ваш URL
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(TodoApi::class.java)
    }

    @Provides
    @Singleton
    fun provideTodoRepository(
        localDataSource: TodoDao,
        remoteDataSource: TodoApi
    ): TodoRepository {
        return TodoRepositoryImpl(localDataSource, remoteDataSource)
    }
}
