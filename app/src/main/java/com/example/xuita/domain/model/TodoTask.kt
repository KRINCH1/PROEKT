package com.example.xuita.domain.model

import java.time.LocalDateTime

data class TodoTask(
    val id: Long? = null,
    val title: String,
    val description: String,
    val priority: Priority,
    val dueDate: LocalDateTime? = null,
    val isCompleted: Boolean = false,
    val category: String,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now()
) {
    val isOverdue: Boolean
        get() = dueDate?.isBefore(LocalDateTime.now()) == true && !isCompleted
}

enum class Priority {
    LOW, MEDIUM, HIGH
}
