package com.skillforge.app

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class CourseUnitTest {

    @Test
    fun rating_isCorrect() {

        val rating = 4.7

        assertThat(rating).isGreaterThan(4.0)
    }
}