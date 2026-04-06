package com.example.androidproject.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidproject.data.MetObject
import com.example.androidproject.data.local.FavoriteArtwork
import com.example.androidproject.data.local.FilterPreferences
import com.example.androidproject.di.FilterBadgeCache
import com.example.androidproject.domain.MuseumRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class MuseumViewModel(
    private val repository: MuseumRepository,
    private val filterPreferences: FilterPreferences,
    val filterBadgeCache: FilterBadgeCache
) : ViewModel() {

    private val _artworksState = MutableStateFlow<UiState<List<MetObject>>>(UiState.Loading)
    val artworksState = _artworksState.asStateFlow()

    private val _detailState = MutableStateFlow<UiState<MetObject>>(UiState.Loading)
    val detailState = _detailState.asStateFlow()

    val filterSettings = filterPreferences.filterFlow.stateIn(
        viewModelScope,
        SharingStarted.Eagerly,
        com.example.androidproject.data.local.FilterSettings("", true)
    )

    val favorites: StateFlow<List<FavoriteArtwork>> = repository.getFavorites()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    private var searchJob: Job? = null

    init {
        viewModelScope.launch {
            filterSettings.collect { settings ->
                filterBadgeCache.isBadgeVisible.value = settings.query != "" || !settings.hasImages
                loadArtworks(settings.query, settings.hasImages)
            }
        }
    }

    private fun loadArtworks(query: String, hasImages: Boolean) {
        searchJob?.cancel()
        searchJob = viewModelScope.launch(Dispatchers.IO) {
            _artworksState.value = UiState.Loading
            try {
                val artworks = repository.getTopArtworks(query, hasImages)
                if (artworks.isEmpty()) _artworksState.value = UiState.Error("Ничего не найдено")
                else _artworksState.value = UiState.Success(artworks)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _artworksState.value = UiState.Error(e.localizedMessage ?: "Ошибка сети")
            }
        }
    }

    fun loadArtworkDetail(id: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            _detailState.value = UiState.Loading
            try {
                _detailState.value = UiState.Success(repository.getArtworkDetails(id))
            } catch (e: Exception) {
                _detailState.value = UiState.Error(e.localizedMessage ?: "Ошибка сети")
            }
        }
    }

    fun saveFilters(query: String, hasImages: Boolean) {
        viewModelScope.launch { filterPreferences.saveFilters(query, hasImages) }
    }

    fun isFavorite(id: Int) = repository.isFavorite(id)

    fun toggleFavorite(artwork: MetObject, isFavorite: Boolean) {
        viewModelScope.launch(Dispatchers.IO) { repository.toggleFavorite(artwork, isFavorite) }
    }

    fun retry() {
        val currentSettings = filterSettings.value
        loadArtworks(currentSettings.query, currentSettings.hasImages)
    }
}