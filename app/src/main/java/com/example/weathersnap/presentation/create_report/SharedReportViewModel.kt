package com.example.weathersnap.presentation.create_report

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class SharedReportViewModel : ViewModel() {

    private val _imagePath =
        MutableStateFlow<String?>(null)

    val imagePath:
            StateFlow<String?> =
        _imagePath.asStateFlow()

    private val _originalSize =
        MutableStateFlow(0L)

    val originalSize:
            StateFlow<Long> =
        _originalSize.asStateFlow()

    private val _compressedSize =
        MutableStateFlow(0L)

    val compressedSize:
            StateFlow<Long> =
        _compressedSize.asStateFlow()

    fun updateImage(

        imagePath: String,

        originalSize: Long,

        compressedSize: Long
    ) {

        _imagePath.value =
            imagePath

        _originalSize.value =
            originalSize

        _compressedSize.value =
            compressedSize
    }
}