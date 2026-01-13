package org.example.project

actual class Platform {
    actual val name: String = "Desktop JVM"
}

actual fun getPlatform(): Platform = Platform()
