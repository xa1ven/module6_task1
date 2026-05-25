package com.example.task_1.domain.repository

import com.example.task_1.domain.model.Photo

interface PhotoRepository {
    suspend fun getPhotos(limit: Int = 30): List<Photo>
    suspend fun getPhotoById(id: Int): Photo
}
