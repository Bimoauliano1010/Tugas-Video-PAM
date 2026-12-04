package com.app.minggu3

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform