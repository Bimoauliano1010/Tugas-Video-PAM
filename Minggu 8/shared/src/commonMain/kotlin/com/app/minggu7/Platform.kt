package com.app.minggu7

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
