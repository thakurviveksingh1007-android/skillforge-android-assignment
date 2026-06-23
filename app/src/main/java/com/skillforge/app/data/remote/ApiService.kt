package com.skillforge.app.data.remote

import com.skillforge.app.data.model.ApiResponse
import retrofit2.http.GET

interface ApiService {

    @GET("data.json")
    suspend fun getCourses(): ApiResponse
}