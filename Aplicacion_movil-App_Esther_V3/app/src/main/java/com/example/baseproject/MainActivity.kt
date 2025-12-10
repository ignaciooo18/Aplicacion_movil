package com.example.baseproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.baseproject.ui.navigation.ShowcaseNavigation
import com.example.baseproject.ui.theme.BaseProjectTheme
import com.google.firebase.FirebaseApp // 👈 IMPORTANTE: Esta importación

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 🔧 SOLUCIÓN: Iniciamos Firebase manualmente aquí
        FirebaseApp.initializeApp(this)

        setContent {
            BaseProjectTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ShowcaseNavigation(
                        onBackClick = { finish() }
                    )
                }
            }
        }
    }
}