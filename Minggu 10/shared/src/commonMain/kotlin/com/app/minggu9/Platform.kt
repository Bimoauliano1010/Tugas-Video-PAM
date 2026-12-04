package com.app.minggu9

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
