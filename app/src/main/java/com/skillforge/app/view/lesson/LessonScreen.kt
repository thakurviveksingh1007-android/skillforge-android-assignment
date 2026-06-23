package com.skillforge.app.view.lesson

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.skillforge.app.view.shared.SharedViewModel
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
@Composable
fun LessonScreen(
    sharedViewModel: SharedViewModel
) {

    val lesson by sharedViewModel.selectedLesson.collectAsState()
    val course by sharedViewModel.selectedCourse.collectAsState()

    var selectedTab by remember {
        mutableStateOf(0)
    }

    lesson?.let { currentLesson ->

        Column(
            modifier = Modifier.fillMaxSize()
        ) {

            // HEADER

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(230.dp)
                    .background(
                        Brush.verticalGradient(
                            listOf(
                                Color(0xFF0F3F3C),
                                Color(0xFF14635B)
                            )
                        )
                    )
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement =
                            Arrangement.SpaceBetween
                    ) {

                        Surface(
                            shape = CircleShape,
                            color = Color(0xFF143A37)
                        ) {

                            Box(
                                modifier = Modifier.padding(10.dp)
                            ) {
                                Text(
                                    "‹",
                                    color = Color.White
                                )
                            }
                        }

                        Surface(
                            shape = CircleShape,
                            color = Color(0xFF143A37)
                        ) {

                            Box(
                                modifier = Modifier.padding(10.dp)
                            ) {
                                Text(
                                    "⋮",
                                    color = Color.White
                                )
                            }
                        }
                    }

                    Spacer(
                        modifier = Modifier.height(22.dp)
                    )

                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {

                        Surface(
                            shape = CircleShape,
                            color = Color.White
                        ) {

                            Box(
                                modifier = Modifier.padding(18.dp)
                            ) {
                                Text("▶")
                            }
                        }
                    }

                    Spacer(
                        modifier = Modifier.height(20.dp)
                    )

                    Text(
                        text = course?.title ?: "",
                        color = Color.White,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    LinearProgressIndicator(
                        progress = { 0.35f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(4.dp)
                    )

                    Spacer(
                        modifier = Modifier.height(4.dp)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement =
                            Arrangement.SpaceBetween
                    ) {

                        Text(
                            "02:14",
                            color = Color.White,
                            fontSize = 12.sp
                        )

                        Text(
                            "06:00",
                            color = Color.White,
                            fontSize = 12.sp
                        )
                    }
                }
            }

            // LESSON INFO

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text =
                        "LESSON 1 • ${course?.title}",
                    color = Color(0xFF16C2A3),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(
                    modifier = Modifier.height(8.dp)
                )

                Text(
                    text = currentLesson.title,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(
                    modifier = Modifier.height(6.dp)
                )

                Text(
                    text = currentLesson.content,
                    color = Color.Gray
                )
            }

            // TABS

            TabRow(
                selectedTabIndex = selectedTab
            ) {

                Tab(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    text = { Text("Lessons") }
                )

                Tab(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    text = { Text("Notes") }
                )

                Tab(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    text = { Text("Resources") }
                )
            }

            when (selectedTab) {

                0 -> {

                    LazyColumn {

                        course?.lessons?.let { lessons ->

                            items(lessons) { lesson ->

                                val selected =
                                    lesson.id ==
                                            currentLesson.id

                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(
                                            horizontal = 16.dp,
                                            vertical = 6.dp
                                        )
                                        .then(
                                            if (selected)
                                                Modifier.border(
                                                    1.dp,
                                                    Color(0xFF16C2A3),
                                                    RoundedCornerShape(
                                                        16.dp
                                                    )
                                                )
                                            else Modifier
                                        ),
                                    shape =
                                        RoundedCornerShape(16.dp),
                                    colors =
                                        CardDefaults.cardColors(
                                            containerColor =
                                                if (selected)
                                                    Color(
                                                        0xFFEAFBF8
                                                    )
                                                else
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

                                        Surface(
                                            shape =
                                                CircleShape,
                                            color =
                                                if (selected)
                                                    Color(
                                                        0xFF16C2A3
                                                    )
                                                else
                                                    Color(
                                                        0xFFEFF5F4
                                                    )
                                        ) {

                                            Box(
                                                modifier =
                                                    Modifier.padding(
                                                        10.dp
                                                    )
                                            ) {

                                                Text(
                                                    if (selected)
                                                        "❚❚"
                                                    else if (lesson.isFree)
                                                        "▶"
                                                    else
                                                        "🔒"
                                                )
                                            }
                                        }

                                        Spacer(
                                            modifier =
                                                Modifier.width(
                                                    12.dp
                                                )
                                        )

                                        Column(
                                            modifier =
                                                Modifier.weight(
                                                    1f
                                                )
                                        ) {

                                            Text(
                                                text =
                                                    lesson.title,
                                                fontWeight =
                                                    FontWeight.SemiBold
                                            )

                                            Text(
                                                text =
                                                    if (selected)
                                                        "Now playing • ${lesson.durationMinutes} min"
                                                    else
                                                        "${lesson.durationMinutes} min",
                                                fontSize =
                                                    12.sp,
                                                color =
                                                    Color.Gray
                                            )
                                        }

                                        if (lesson.isFree && !selected) {

                                            Surface(
                                                color =
                                                    Color(
                                                        0xFFEAFBF8
                                                    ),
                                                shape =
                                                    RoundedCornerShape(
                                                        20.dp
                                                    )
                                            ) {

                                                Text(
                                                    text =
                                                        "FREE",
                                                    color =
                                                        Color(
                                                            0xFF16C2A3
                                                        ),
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
                    }
                }

                1 -> {

                    Box(
                        modifier = Modifier
                            .fillMaxSize(),
                        contentAlignment =
                            Alignment.Center
                    ) {

                        Text("Notes Coming Soon")
                    }
                }

                2 -> {

                    Box(
                        modifier = Modifier
                            .fillMaxSize(),
                        contentAlignment =
                            Alignment.Center
                    ) {

                        Text("Resources Coming Soon")
                    }
                }
            }
        }
    }
}