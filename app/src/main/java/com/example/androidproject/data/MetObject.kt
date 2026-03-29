package com.example.androidproject.data

import com.google.gson.annotations.SerializedName

data class MetObject(
    @SerializedName("objectID") val objectID: Int,
    @SerializedName("title") val title: String? = "",
    @SerializedName("artistDisplayName") val artistDisplayName: String? = "",
    @SerializedName("objectDate") val objectDate: String? = "",
    @SerializedName("medium") val medium: String? = "",
    @SerializedName("department") val department: String? = "",
    @SerializedName("dimensions") val dimensions: String? = "",
    @SerializedName("primaryImageSmall") val primaryImageSmall: String? = "",
    @SerializedName("culture") val culture: String? = "",
    @SerializedName("creditLine") val creditLine: String? = "",
    @SerializedName("repository") val repository: String? = "",
    @SerializedName("objectURL") val objectURL: String? = ""
)