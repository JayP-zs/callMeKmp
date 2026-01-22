package com.zopping.callmekmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform