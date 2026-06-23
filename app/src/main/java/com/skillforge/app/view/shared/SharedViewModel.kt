package com.skillforge.app.view.shared

import androidx.lifecycle.ViewModel
import com.skillforge.app.data.model.Course
import com.skillforge.app.data.model.Lesson
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class SharedViewModel : ViewModel() {

    private val _selectedCourse =
        MutableStateFlow<Course?>(null)

    val selectedCourse =
        _selectedCourse.asStateFlow()

    private val _selectedLesson =
        MutableStateFlow<Lesson?>(null)

    val selectedLesson =
        _selectedLesson.asStateFlow()

    fun setCourse(course: Course) {
        _selectedCourse.value = course
    }

    fun setLesson(lesson: Lesson) {
        _selectedLesson.value = lesson
    }
}