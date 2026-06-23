package com.skillforge.app.view.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.skillforge.app.data.model.Course
import com.skillforge.app.util.UiState
import com.skillforge.app.view.components.CategoryCard
import com.skillforge.app.view.components.CourseCard
import com.skillforge.app.view.components.ErrorView
import com.skillforge.app.view.components.LoadingView

@Composable
fun HomeScreen(
    onCourseClick: (Course) -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {

    val state by viewModel.uiState.collectAsState()

    when (state) {

        is UiState.Loading -> {
            LoadingView()
        }

        is UiState.Error -> {
            ErrorView(
                message = (state as UiState.Error).message
            )
        }

        is UiState.Success -> {

            val response =
                (state as UiState.Success).data

            val categories =
                response.categories

            val courses =
                categories.flatMap {
                    it.courses
                }

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFF8F8F8))
                    .padding(horizontal = 20.dp),
                contentPadding = PaddingValues(
                    top = 20.dp,
                    bottom = 20.dp
                )
            ) {

                item {

                    Spacer(
                        modifier = Modifier.height(12.dp)
                    )

                    Text(
                        text = "Welcome back",
                        color = Color(0xFF9E9E9E),
                        style = MaterialTheme.typography.bodySmall
                    )

                    Spacer(
                        modifier = Modifier.height(4.dp)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Text(
                            text = "Find your next skill",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f)
                        )

                        Card(
                            shape = CircleShape,
                            colors = CardDefaults.cardColors(
                                containerColor = Color.White
                            )
                        ) {

                            IconButton(
                                onClick = {}
                            ) {

                                Icon(
                                    imageVector =
                                        Icons.Outlined.Notifications,
                                    contentDescription = null
                                )
                            }
                        }

                        Spacer(
                            modifier = Modifier.width(10.dp)
                        )

                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .background(
                                    Color(0xFF16C2A3),
                                    CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {

                            Text(
                                text = "AS",
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(
                        modifier = Modifier.height(20.dp)
                    )

                    OutlinedTextField(
                        value = "",
                        onValueChange = {},
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        leadingIcon = {
                            Icon(
                                imageVector =
                                    Icons.Outlined.Search,
                                contentDescription = null
                            )
                        },
                        placeholder = {
                            Text(
                                text =
                                    "Search courses, topics..."
                            )
                        },
                        singleLine = true
                    )

                    Spacer(
                        modifier = Modifier.height(28.dp)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement =
                            Arrangement.SpaceBetween
                    ) {

                        Text(
                            text = "Categories",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "See all",
                            color = Color(0xFF16C2A3),
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    Spacer(
                        modifier = Modifier.height(14.dp)
                    )

                    LazyRow {

                        items(categories) { category ->

                            CategoryCard(
                                name = category.name,
                                courseCount = category.courseCount
                            )
                        }
                    }

                    Spacer(
                        modifier = Modifier.height(28.dp)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement =
                            Arrangement.SpaceBetween
                    ) {

                        Text(
                            text = "Popular courses",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "See all",
                            color = Color(0xFF16C2A3),
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    Spacer(
                        modifier = Modifier.height(16.dp)
                    )
                }

                items(courses) { course ->

                    CourseCard(
                        course = course,
                        onClick = {
                            onCourseClick(course)
                        }
                    )
                }
            }
        }
    }
}