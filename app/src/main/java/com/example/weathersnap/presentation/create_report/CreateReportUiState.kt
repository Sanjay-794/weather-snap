package com.example.weathersnap.presentation.create_report

data class CreateReportUiState(

    val notes: String = "",

    val imagePath: String? = null,

    val originalImageSize: Long = 0L,

    val compressedImageSize: Long = 0L,

    val isSaving: Boolean = false,

    val isSaved: Boolean = false,

    val error: String? = null
)