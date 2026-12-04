package com.app.minggu9

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.app.minggu8.BuildConfig

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            App(kunci = BuildConfig.GEMINI_API_KEY)
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    App(kunci = BuildConfig.GEMINI_API_KEY)
}
