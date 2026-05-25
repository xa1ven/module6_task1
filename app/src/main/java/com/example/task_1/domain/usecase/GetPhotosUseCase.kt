package com.example.task_1.domain.usecase

import com.example.task_1.domain.model.Photo
import com.example.task_1.domain.repository.PhotoRepository

class GetPhotosUseCase(private val repository: PhotoRepository) {
    suspend operator fun invoke(limit: Int = 30): List<Photo> =
        repository.getPhotos(limit)
}
