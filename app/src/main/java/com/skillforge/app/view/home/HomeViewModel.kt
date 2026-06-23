package com.skillforge.app.view.home


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.skillforge.app.data.model.ApiResponse
import com.skillforge.app.data.repository.CourseRepository
import com.skillforge.app.util.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import java.io.IOException

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: CourseRepository
) : ViewModel() {

    private val _uiState =
        MutableStateFlow<UiState<ApiResponse>>(UiState.Loading)

    val uiState: StateFlow<UiState<ApiResponse>>
        get() = _uiState

    init {
        getCourses()
    }

    private fun getCourses() {

        viewModelScope.launch {

            try {

                _uiState.value = UiState.Loading

                delay(2000)

                val response =
                    repository.getCourses()

                _uiState.value =
                    UiState.Success(response)

            } catch (e: Exception) {

                val errorMessage = when (e) {

                    is UnknownHostException ->
                        "No Internet Connection"

                    is SocketTimeoutException ->
                        "Connection Timeout"

                    is IOException ->
                        "Network Error"

                    else ->
                        "Something went wrong"
                }

                _uiState.value = UiState.Error(errorMessage)
            }
        }
    }
}