package com.example.androidproject.data.network

import com.google.gson.annotations.SerializedName

data class SearchResponse(
    @SerializedName("total") val total: Int,
    @SerializedName("objectIDs") val objectIDs: List<Int>?
)