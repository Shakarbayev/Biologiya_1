package com.example.myapplication.data.remote

import com.google.gson.annotations.SerializedName

data class BioCatalogDto(
    @SerializedName("version") val version: Int,
    @SerializedName("updatedAt") val updatedAt: String,
    @SerializedName("appName") val appName: String,
    @SerializedName("books") val books: List<RemoteBookDto>,
    @SerializedName("officialSamples") val officialSamples: List<OfficialSampleDto>
)
