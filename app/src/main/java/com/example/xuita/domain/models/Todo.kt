package com.example.xuita.domain.models

data class Todo(
    val id: Int,
    val title: String,
    val description: String?,
    val completed: Boolean,
    val createdAt: String,
    val priority: Priority
) {
    enum class Priority {
        LOW, MEDIUM, HIGH
    }
}
