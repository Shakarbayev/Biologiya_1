package com.example.myapplication.data.remote

import com.google.gson.Gson
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.IOException

class BioCatalogApi {
    private val client = OkHttpClient()
    private val gson = Gson()

    suspend fun fetchCatalog(url: String): BioCatalogDto? {
        val request = Request.Builder()
            .url(url)
            .build()

        return try {
            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) throw IOException("Unexpected code $response")
                val body = response.body?.string()
                gson.fromJson(body, BioCatalogDto::class.java)
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}
