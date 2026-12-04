package com.app.minggu7

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Minggu7",
    ) {
        App(DriverFactory())
    }
}
