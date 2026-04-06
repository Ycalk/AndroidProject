package com.example.androidproject.di

import kotlinx.coroutines.flow.MutableStateFlow

class FilterBadgeCache {
    val isBadgeVisible = MutableStateFlow(false)
}