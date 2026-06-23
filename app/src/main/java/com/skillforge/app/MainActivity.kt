package com.skillforge.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import dagger.hilt.android.AndroidEntryPoint
import com.skillforge.app.navigation.AppNavGraph
import com.skillforge.app.ui.theme.SkillforgeTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {
        super.onCreate(savedInstanceState)

        setContent {

            SkillforgeTheme(
                darkTheme = true,
                dynamicColor = false
            ) {
                AppNavGraph()
            }
        }
    }
}