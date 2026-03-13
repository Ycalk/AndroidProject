package com.example.androidproject.viewmodel

import androidx.lifecycle.ViewModel
import com.example.androidproject.data.MetObject
import com.example.androidproject.data.MockData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class MuseumViewModel : ViewModel() {
    private val _artworks = MutableStateFlow(MockData.artworks)
    val artworks: StateFlow<List<MetObject>> = _artworks.asStateFlow()

    fun getArtworkById(id: Int): MetObject? {
        return _artworks.value.find { it.objectID == id }
    }
}