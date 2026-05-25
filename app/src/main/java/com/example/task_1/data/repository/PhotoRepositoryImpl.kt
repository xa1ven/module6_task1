package com.example.task_1.data.repository

import com.example.task_1.data.mock.mockPhotos
import com.example.task_1.data.remote.api.PhotoApi
import com.example.task_1.data.remote.dto.PhotoDto
import com.example.task_1.domain.model.Photo
import com.example.task_1.domain.repository.PhotoRepository

class PhotoRepositoryImpl(private val api: PhotoApi) : PhotoRepository {
    override suspend fun getPhotos(limit: Int): List<Photo> {
        return try {
            api.getPhotos(limit).map { it.toPhoto() }
        } catch (e: Exception) {
            mockPhotos
        }
    }

    override suspend fun getPhotoById(id: Int): Photo {
        return try {
            api.getPhotoById(id).toPhoto()
        } catch (e: Exception) {
            mockPhotos.find { it.id == id } ?: mockPhotos.first()
        }
    }

    private fun PhotoDto.toPhoto() = Photo(
        id = id.toInt(),
        title = "Photo #$id",
        author = author,
        category = "",
        url = downloadUrl,
        thumbnailUrl = downloadUrl
    )
}
