package dev.vinicius.portfoliokmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform