package com.app.minggu10

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
