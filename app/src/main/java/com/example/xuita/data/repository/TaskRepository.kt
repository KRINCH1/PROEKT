package com.example.xuita.data.repository

import com.example.xuita.data.model.TaskDto
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class TaskRepository {
    private val _tasks = MutableStateFlow<List<TaskDto>>(emptyList())
    val tasks: Flow<List<TaskDto>> = _tasks.asStateFlow()

    suspend fun addTask(task: TaskDto) {
        _tasks.value = _tasks.value + task
    }

    suspend fun updateTask(task: TaskDto) {
        _tasks.value = _tasks.value.map { if (it.id == task.id) task else it }
    }

    suspend fun deleteTask(taskId: Int) {
        _tasks.value = _tasks.value.filter { it.id != taskId }
    }

    suspend fun toggleTaskCompletion(taskId: Int) {
        _tasks.value = _tasks.value.map { task ->
            if (task.id == taskId) task.copy(completed = !task.completed) else task
        }
    }
}