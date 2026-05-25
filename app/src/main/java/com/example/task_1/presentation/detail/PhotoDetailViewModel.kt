package com.example.task_1.presentation.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.task_1.data.remote.RetrofitInstance
import com.example.task_1.data.repository.PhotoRepositoryImpl
import com.example.task_1.domain.model.Photo
import com.example.task_1.domain.usecase.GetPhotoByIdUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class PhotoDetailState {
    object Loading : PhotoDetailState()
    data class Success(val photo: Photo) : PhotoDetailState()
    data class Error(val message: String) : PhotoDetailState()
}

class PhotoDetailViewModel : ViewModel() {
    private val repository = PhotoRepositoryImpl(RetrofitInstance.api)
    private val getPhotoByIdUseCase = GetPhotoByIdUseCase(repository)

    private val _state = MutableStateFlow<PhotoDetailState>(PhotoDetailState.Loading)
    val state: StateFlow<PhotoDetailState> = _state

    fun loadPhoto(id: Int) {
        viewModelScope.launch {
            _state.value = PhotoDetailState.Loading
            try {
                val photo = getPhotoByIdUseCase(id)
                _state.value = PhotoDetailState.Success(photo)
            } catch (e: Exception) {
                _state.value = PhotoDetailState.Error(e.message ?: "Неизвестная ошибка")
            }
        }
    }
}
