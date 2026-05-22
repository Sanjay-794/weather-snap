package com.example.weathersnap.utils

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import java.io.File
import java.io.FileOutputStream

object ImageCompressor {

    fun compressImage(
        context: Context,
        imagePath: String
    ): Triple<String, Long, Long> {

        val originalFile =
            File(imagePath)

        val originalSize =
            originalFile.length()

        val bitmap =
            BitmapFactory.decodeFile(
                originalFile.absolutePath
            )

        val compressedFile =
            File(
                context.cacheDir,
                "COMPRESSED_${
                    System.currentTimeMillis()
                }.jpg"
            )

        val outputStream =
            FileOutputStream(compressedFile)

        bitmap.compress(
            Bitmap.CompressFormat.JPEG,
            40,
            outputStream
        )

        outputStream.flush()
        outputStream.close()

        val compressedSize =
            compressedFile.length()

        return Triple(
            compressedFile.absolutePath,
            originalSize,
            compressedSize
        )
    }
}