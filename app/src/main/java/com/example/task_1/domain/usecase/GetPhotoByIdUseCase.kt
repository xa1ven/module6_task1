package com.example.task_1.domain.usecase

import com.example.task_1.domain.model.Photo
import com.example.task_1.domain.repository.PhotoRepository

class GetPhotoByIdUseCase(private val repository: PhotoRepository) {
    suspend operator fun invoke(id: Int): Photo =
        repository.getPhotoById(id)
}
