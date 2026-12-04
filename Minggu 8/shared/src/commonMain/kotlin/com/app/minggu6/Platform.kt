package com.app.minggu6

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform