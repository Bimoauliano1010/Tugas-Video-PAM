package com.app.minggu4

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableStateFlow

fun main() = runBlocking {
    val state = MutableStateFlow("")
    val ui = launch { state.collect { println("UI menggambar: '$it'") } }
    delay(100); state.value = "AC"
    delay(100); state.value = "AC mati"
    delay(100); state.value = "AC"
    delay(100); ui.cancel()
}