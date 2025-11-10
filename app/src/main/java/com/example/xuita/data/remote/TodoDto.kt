package com.example.xuita.data.remote

import com.google.gson.annotations.SerializedName

data class TodoDto(
    @SerializedName("id") val id: Int,
    @SerializedName("title") val title: String,
    @SerializedName("description") val description: String?,
    @SerializedName("completed") val completed: Boolean,
    @SerializedName("createdAt") val createdAt: String,
    @SerializedName("priority") val priority: String
)
