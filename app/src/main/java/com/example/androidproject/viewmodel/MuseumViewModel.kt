package com.example.androidproject.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidproject.data.MetObject
import com.example.androidproject.data.MuseumRepositoryImpl
import com.example.androidproject.data.network.RetrofitInstance
import com.example.androidproject.domain.MuseumRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MuseumViewModel : ViewModel() {
    private val repository: MuseumRepository = MuseumRepositoryImpl(RetrofitInstance.api)

    private val _artworksState = MutableStateFlow<UiState<List<MetObject>>>(UiState.Loading)
    val artworksState: StateFlow<UiState<List<MetObject>>> = _artworksState.asStateFlow()

    private val _detailState = MutableStateFlow<UiState<MetObject>>(UiState.Loading)
    val detailState: StateFlow<UiState<MetObject>> = _detailState.asStateFlow()

    init {
        loadArtworks("sunflowers")
    }

    fun loadArtworks(query: String) {
        viewModelScope.launch(Dispatchers.IO) {
            _artworksState.value = UiState.Loading
            try {
                val artworks = repository.getTopArtworks(query)
                if (artworks.isEmpty()) {
                    _artworksState.value = UiState.Error("Ничего не найдено")
                } else {
                    _artworksState.value = UiState.Success(artworks)
                }
            } catch (e: Exception) {
                _artworksState.value = UiState.Error(e.localizedMessage ?: "Ошибка сети")
            }
        }
    }

    fun loadArtworkDetail(id: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            _detailState.value = UiState.Loading
            try {
                val artwork = repository.getArtworkDetails(id)
                _detailState.value = UiState.Success(artwork)
            } catch (e: Exception) {
                _detailState.value = UiState.Error(e.localizedMessage ?: "Ошибка сети")
            }
        }
    }
}