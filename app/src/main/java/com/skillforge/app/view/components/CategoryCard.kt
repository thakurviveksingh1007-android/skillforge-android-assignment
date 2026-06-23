package com.skillforge.app.view.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun CategoryCard(
    name: String,
    courseCount: Int
) {

    Card(
        modifier = Modifier
            .width(145.dp)
            .height(150.dp)
            .padding(end = 12.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 1.dp
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(14.dp)
        ) {

            Box(
                modifier = Modifier
                    .size(36.dp)
                    .background(
                        color = Color(0xFFE7F8F4),
                        shape = RoundedCornerShape(10.dp)
                    )
            ) {

                Box(
                    modifier = Modifier
                        .size(16.dp)
                        .background(
                            color = Color(0xFF16C2A3),
                            shape = RoundedCornerShape(4.dp)
                        )
                        .align(androidx.compose.ui.Alignment.Center)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = name,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF202020)
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "$courseCount courses",
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFF9E9E9E)
            )
        }
    }
}