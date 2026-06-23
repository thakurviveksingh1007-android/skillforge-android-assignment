package com.skillforge.app.data.repository

import com.skillforge.app.data.remote.ApiService
import javax.inject.Inject

class CourseRepository @Inject constructor(
    private val apiService: ApiService
) {

    suspend fun getCourses() =
        apiService.getCourses()
}