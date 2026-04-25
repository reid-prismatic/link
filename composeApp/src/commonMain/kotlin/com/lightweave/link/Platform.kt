package com.lightweave.link

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform