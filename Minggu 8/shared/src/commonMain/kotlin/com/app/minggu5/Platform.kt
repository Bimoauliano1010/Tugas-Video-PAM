package com.app.minggu5

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform