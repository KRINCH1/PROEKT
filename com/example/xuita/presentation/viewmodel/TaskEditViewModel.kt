package com.example.xuita.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.xuita.domain.model.Priority
import com.example.xuita.domain.model.TodoTask
import com.example.xuita.domain.usecase.AddTaskUseCase
import com.example.xuita.domain.usecase.GetTaskByIdUseCase
import com.example.xuita.domain.usecase.UpdateTaskUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import javax.inject.Inject

@HiltViewModel
class TaskEditViewModel @Inject constructor(
    private val addTaskUseCase: AddTaskUseCase,
    private val updateTaskUseCase: UpdateTaskUseCase,
    private val getTaskByIdUseCase: GetTaskByIdUseCase
) : ViewModel() {

    private val _title = MutableStateFlow("")
    val title: StateFlow<String> = _title.asStateFlow()

    private val _description = MutableStateFlow("")
    val description: StateFlow<String> = _description.asStateFlow()

    private val _priority = MutableStateFlow(Priority.MEDIUM)
    val priority: StateFlow<Priority> = _priority.asStateFlow()

    private val _category = MutableStateFlow("Personal")
    val category: StateFlow<String> = _category.asStateFlow()

    private val _dueDate = MutableStateFlow<LocalDateTime?>(null)
    val dueDate: StateFlow<LocalDateTime?> = _dueDate.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    private val _isSaved = MutableStateFlow(false)
    val isSaved: StateFlow<Boolean> = _isSaved.asStateFlow()

    fun setTitle(title: String) {
        _title.value = title
    }

    fun setDescription(description: String) {
        _description.value = description
    }

    fun setPriority(priority: Priority) {
        _priority.value = priority
    }

    fun setCategory(category: String) {
        _category.value = category
    }

    fun setDueDate(dueDate: LocalDateTime?) {
        _dueDate.value = dueDate
    }

    fun loadTask(taskId: Long) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                getTaskByIdUseCase(taskId).collect { task ->
                    task?.let {
                        _title.value = it.title
                        _description.value = it.description
                        _priority.value = it.priority
                        _category.value = it.category
                        _dueDate.value = it.dueDate
                    }
                    _isLoading.value = false
                }
            } catch (e: Exception) {
                _error.value = "Failed to load task: "
                _isLoading.value = false
            }
        }
    }

    fun saveTask(existingTaskId: Long? = null) {
        if (_title.value.isBlank()) {
            _error.value = "Title cannot be empty"
            return
        }

        viewModelScope.launch {
            _isLoading.value = true
            try {
                val task = TodoTask(
                    id = existingTaskId,
                    title = _title.value,
                    description = _description.value,
                    priority = _priority.value,
                    dueDate = _dueDate.value,
                    category = _category.value
                )

                if (existingTaskId != null) {
                    updateTaskUseCase(task)
                } else {
                    addTaskUseCase(task)
                }
                
                _isSaved.value = true
                _isLoading.value = false
            } catch (e: Exception) {
                _error.value = "Failed to save task: "
                _isLoading.value = false
            }
        }
    }

    fun clearError() {
        _error.value = null
    }

    fun resetSaveState() {
        _isSaved.value = false
    }
}
