package com.app.minggu9

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Minggu9",
    ) {
        App(kunci = System.getenv("GEMINI_API_KEY") ?: "")
    }
}
