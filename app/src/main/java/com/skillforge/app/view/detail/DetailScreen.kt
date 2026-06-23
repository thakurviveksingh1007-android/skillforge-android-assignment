package com.skillforge.app.view.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.skillforge.app.data.model.Lesson
import com.skillforge.app.view.shared.SharedViewModel

@Composable
fun DetailScreen(
    sharedViewModel: SharedViewModel,
    onLessonClick: (Lesson) -> Unit
) {

    val course by sharedViewModel.selectedCourse.collectAsState()

    course?.let { course ->

        Box(
            modifier = Modifier.fillMaxSize()
        ) {

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 100.dp)
            ) {

                item {

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(260.dp)
                            .background(
                                Brush.verticalGradient(
                                    listOf(
                                        Color(0xFF15C8B4),
                                        Color(0xFF11998E)
                                    )
                                )
                            )
                    ) {

                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(20.dp)
                        ) {

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement =
                                    Arrangement.SpaceBetween
                            ) {

                                Surface(
                                    shape = CircleShape,
                                    color = Color.White
                                ) {

                                    Box(
                                        modifier = Modifier.padding(10.dp)
                                    ) {
                                        Text("‹")
                                    }
                                }

                                Surface(
                                    shape = CircleShape,
                                    color = Color.White
                                ) {

                                    Box(
                                        modifier = Modifier.padding(10.dp)
                                    ) {
                                        Text("🔖")
                                    }
                                }
                            }

                            Spacer(
                                modifier = Modifier.height(24.dp)
                            )

                            AsyncImage(
                                model = course.thumbnailUrl,
                                contentDescription = null,
                                modifier = Modifier
                                    .width(110.dp)
                                    .height(70.dp)
                                    .clip(
                                        RoundedCornerShape(10.dp)
                                    ),
                                contentScale =
                                    ContentScale.Crop
                            )

                            Spacer(
                                modifier = Modifier.height(10.dp)
                            )

                            Text(
                                text = course.title,
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 26.sp
                            )

                            Spacer(
                                modifier = Modifier.height(8.dp)
                            )

                            Row {

                                course.tags.take(3)
                                    .forEach { tag ->

                                        Surface(
                                            shape =
                                                RoundedCornerShape(20.dp),
                                            color = Color.White
                                        ) {

                                            Text(
                                                text = tag,
                                                modifier =
                                                    Modifier.padding(
                                                        horizontal = 10.dp,
                                                        vertical = 4.dp
                                                    ),
                                                fontSize = 10.sp
                                            )
                                        }

                                        Spacer(
                                            modifier =
                                                Modifier.width(6.dp)
                                        )
                                    }
                            }
                        }
                    }

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(
                            text = course.title,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(
                            modifier = Modifier.height(6.dp)
                        )

                        Text(
                            text = course.subtitle,
                            color = Color.Gray
                        )

                        Spacer(
                            modifier = Modifier.height(12.dp)
                        )

                        Text(
                            text =
                                "⭐ ${course.rating}   |   ${course.studentsEnrolled}   |   ${course.durationHours}h   |   ${course.level}",
                            color = Color.DarkGray
                        )

                        Spacer(
                            modifier = Modifier.height(20.dp)
                        )

                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors =
                                CardDefaults.cardColors(
                                    containerColor =
                                        Color.White
                                )
                        ) {

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment =
                                    Alignment.CenterVertically
                            ) {

                                AsyncImage(
                                    model =
                                        course.instructor.avatarUrl,
                                    contentDescription = null,
                                    modifier = Modifier
                                        .size(50.dp)
                                        .clip(CircleShape)
                                )

                                Spacer(
                                    modifier = Modifier.width(12.dp)
                                )

                                Column(
                                    modifier =
                                        Modifier.weight(1f)
                                ) {

                                    Text(
                                        text =
                                            course.instructor.name,
                                        fontWeight =
                                            FontWeight.Bold
                                    )

                                    Text(
                                        text =
                                            course.instructor.title,
                                        fontSize = 12.sp,
                                        color = Color.Gray
                                    )
                                }

                                TextButton(
                                    onClick = {}
                                ) {

                                    Text(
                                        text = "Follow",
                                        color =
                                            Color(0xFF15C8B4)
                                    )
                                }
                            }
                        }

                        Spacer(
                            modifier = Modifier.height(16.dp)
                        )

                        Text(
                            text = course.description,
                            color = Color.DarkGray
                        )

                        Spacer(
                            modifier = Modifier.height(24.dp)
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement =
                                Arrangement.SpaceBetween
                        ) {

                            Text(
                                "Course content",
                                fontWeight =
                                    FontWeight.Bold,
                                fontSize = 18.sp
                            )

                            Text(
                                "${course.lessons.size} lessons"
                            )
                        }

                        Spacer(
                            modifier = Modifier.height(16.dp)
                        )
                    }
                }

                items(course.lessons) { lesson ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                horizontal = 16.dp,
                                vertical = 6.dp
                            )
                            .clickable {
                                onLessonClick(lesson)
                            },
                        shape =
                            RoundedCornerShape(14.dp)
                    ) {

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment =
                                Alignment.CenterVertically
                        ) {

                            Surface(
                                shape = CircleShape,
                                color =
                                    if (lesson.isFree)
                                        Color(0xFFE8F9F6)
                                    else
                                        Color(0xFFF3F3F3)
                            ) {

                                Box(
                                    modifier =
                                        Modifier.padding(10.dp)
                                ) {

                                    Text(
                                        if (lesson.isFree)
                                            "▶"
                                        else
                                            "🔒"
                                    )
                                }
                            }

                            Spacer(
                                modifier = Modifier.width(12.dp)
                            )

                            Column(
                                modifier =
                                    Modifier.weight(1f)
                            ) {

                                Text(
                                    text = lesson.title,
                                    maxLines = 1,
                                    overflow =
                                        TextOverflow.Ellipsis,
                                    fontWeight =
                                        FontWeight.SemiBold
                                )

                                Text(
                                    text =
                                        "${lesson.durationMinutes} min",
                                    color = Color.Gray,
                                    fontSize = 12.sp
                                )
                            }

                            if (lesson.isFree) {

                                Surface(
                                    shape =
                                        RoundedCornerShape(20.dp),
                                    color =
                                        Color(0xFFE8F9F6)
                                ) {

                                    Text(
                                        text = "FREE",
                                        color =
                                            Color(0xFF15C8B4),
                                        modifier =
                                            Modifier.padding(
                                                horizontal = 10.dp,
                                                vertical = 4.dp
                                            )
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Card(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth(),
                shape = RoundedCornerShape(
                    topStart = 20.dp,
                    topEnd = 20.dp
                )
            ) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment =
                        Alignment.CenterVertically
                ) {

                    Column {

                        Text(
                            text = "PRICE",
                            fontSize = 11.sp,
                            color = Color.Gray
                        )

                        Text(
                            text = "Free",
                            color = Color(0xFF15C8B4),
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(
                        modifier = Modifier.width(16.dp)
                    )

                    Button(
                        onClick = {},
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp),
                        shape =
                            RoundedCornerShape(14.dp),
                        colors =
                            ButtonDefaults.buttonColors(
                                containerColor =
                                    Color(0xFF15C8B4)
                            )
                    ) {

                        Text("Enroll now")
                    }
                }
            }
        }
    }
}