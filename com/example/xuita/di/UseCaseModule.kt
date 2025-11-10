package com.example.xuita.di

import com.example.xuita.domain.usecase.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    @Singleton
    fun provideGetTasksUseCase(repository: TodoRepository) = GetTasksUseCase(repository)

    @Provides
    @Singleton
    fun provideGetTaskByIdUseCase(repository: TodoRepository) = GetTaskByIdUseCase(repository)

    @Provides
    @Singleton
    fun provideAddTaskUseCase(repository: TodoRepository) = AddTaskUseCase(repository)

    @Provides
    @Singleton
    fun provideUpdateTaskUseCase(repository: TodoRepository) = UpdateTaskUseCase(repository)

    @Provides
    @Singleton
    fun provideDeleteTaskUseCase(repository: TodoRepository) = DeleteTaskUseCase(repository)

    @Provides
    @Singleton
    fun provideGetTasksByCategoryUseCase(repository: TodoRepository) = GetTasksByCategoryUseCase(repository)
}
