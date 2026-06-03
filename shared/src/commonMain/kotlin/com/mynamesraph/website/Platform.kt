package com.mynamesraph.website

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform