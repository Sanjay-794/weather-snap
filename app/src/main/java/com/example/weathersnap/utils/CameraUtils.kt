package com.example.weathersnap.utils

import android.content.Context
import java.io.File

fun createImageFile(
    context: Context
): File {

    val directory =
        File(
            context.cacheDir,
            "images"
        )

    if (!directory.exists()) {
        directory.mkdirs()
    }

    return File(
        directory,
        "IMG_${System.currentTimeMillis()}.jpg"
    )
}