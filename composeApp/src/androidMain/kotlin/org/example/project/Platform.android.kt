package org.example.project

import android.os.Build

actual class Platform {
    actual val name: String = "Android"
}

actual fun getPlatform(): Platform = Platform()