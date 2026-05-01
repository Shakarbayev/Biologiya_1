package com.example.myapplication.data.remote

import com.google.gson.annotations.SerializedName

data class OfficialSampleDto(
    @SerializedName("id") val id: String,
    @SerializedName("title") val title: String,
    @SerializedName("type") val type: String,
    @SerializedName("url") val url: String,
    @SerializedName("sourceName") val sourceName: String,
    @SerializedName("isOfficial") val isOfficial: Boolean
)
