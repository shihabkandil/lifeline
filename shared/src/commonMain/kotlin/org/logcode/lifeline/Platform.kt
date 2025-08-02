package org.logcode.lifeline

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform