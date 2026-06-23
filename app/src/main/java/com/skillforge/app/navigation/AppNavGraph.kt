package com.skillforge.app.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.skillforge.app.view.detail.DetailScreen
import com.skillforge.app.view.home.HomeScreen
import com.skillforge.app.view.lesson.LessonScreen
import com.skillforge.app.view.shared.SharedViewModel

@Composable
fun AppNavGraph() {

    val navController =
        rememberNavController()

    val sharedViewModel: SharedViewModel =
        viewModel()

    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {

        composable(
            route = Routes.HOME
        ) {

            HomeScreen(
                onCourseClick = { course ->

                    sharedViewModel.setCourse(course)

                    navController.navigate(
                        Routes.DETAIL
                    )
                }
            )
        }

        composable(
            route = Routes.DETAIL
        ) {

            DetailScreen(
                sharedViewModel = sharedViewModel,
                onLessonClick = {

                    sharedViewModel.setLesson(it)

                    navController.navigate(
                        Routes.LESSON
                    )
                }
            )
        }

        composable(
            route = Routes.LESSON
        ) {

            LessonScreen(
                sharedViewModel = sharedViewModel
            )
        }
    }
}