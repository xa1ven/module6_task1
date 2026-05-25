package com.example.task_1.domain.model

data class Photo(
    val id: Int,
    val title: String,
    val author: String,
    val category: String,
    val url: String,
    val thumbnailUrl: String
)
