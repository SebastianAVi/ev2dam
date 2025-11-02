package com.vicente.cineplus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.vicente.cineplus.ui.navigation.AppNavigation
import com.vicente.cineplus.ui.theme.CinePlusTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CinePlusTheme {
                AppNavigation()
            }
        }
    }
}