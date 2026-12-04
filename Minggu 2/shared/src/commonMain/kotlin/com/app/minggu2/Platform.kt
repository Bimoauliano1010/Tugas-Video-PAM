package com.app.minggu2

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform