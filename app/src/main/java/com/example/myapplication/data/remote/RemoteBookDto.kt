package com.example.myapplication.data.remote

import com.google.gson.annotations.SerializedName

data class RemoteBookDto(
    @SerializedName("id") val id: String,
    @SerializedName("title") val title: String,
    @SerializedName("grade") val grade: Int,
    @SerializedName("totalPages") val totalPages: Int,
    @SerializedName("pdfUrl") val pdfUrl: String?,
    @SerializedName("sourceName") val sourceName: String?,
    @SerializedName("isOfficial") val isOfficial: Boolean,
    @SerializedName("copyrightNote") val copyrightNote: String?
)
