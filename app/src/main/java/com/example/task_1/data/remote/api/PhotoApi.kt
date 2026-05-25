package com.example.task_1.data.remote.api

import com.example.task_1.data.remote.dto.PhotoDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface PhotoApi {
    @GET("v2/list")
    suspend fun getPhotos(
        @Query("limit") limit: Int = 30,
        @Query("page") page: Int = 1
    ): List<PhotoDto>

    @GET("id/{id}/info")
    suspend fun getPhotoById(@Path("id") id: Int): PhotoDto
}
