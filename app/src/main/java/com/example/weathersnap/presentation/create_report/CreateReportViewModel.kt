package com.example.weathersnap.presentation.create_report

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weathersnap.data.local.WeatherReportEntity
import com.example.weathersnap.domain.model.Weather
import com.example.weathersnap.domain.usecase.SaveReportUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.File
import javax.inject.Inject

@HiltViewModel
class CreateReportViewModel @Inject constructor(

    private val saveReportUseCase:
    SaveReportUseCase,

    private val savedStateHandle:
    SavedStateHandle

) : ViewModel() {

    private val _uiState =
        MutableStateFlow(

            CreateReportUiState(

                notes =
                savedStateHandle["notes"]
                    ?: "",

                imagePath =
                savedStateHandle["imagePath"],

                originalImageSize =
                savedStateHandle[
                    "originalSize"
                ] ?: 0L,

                compressedImageSize =
                savedStateHandle[
                    "compressedSize"
                ] ?: 0L
            )
        )

    val uiState:
            StateFlow<CreateReportUiState> =
        _uiState.asStateFlow()

    fun updateNotes(
        notes: String
    ) {

        savedStateHandle["notes"] =
            notes

        _uiState.value =
            _uiState.value.copy(
                notes = notes
            )
    }

    fun updateImage(
        imagePath: String,
        originalSize: Long,
        compressedSize: Long
    ) {

        savedStateHandle["imagePath"] =
            imagePath

        savedStateHandle["originalSize"] =
            originalSize

        savedStateHandle["compressedSize"] =
            compressedSize

        _uiState.value =
            _uiState.value.copy(
                imagePath = imagePath,
                originalImageSize = originalSize,
                compressedImageSize = compressedSize
            )
    }

    fun clearTemporaryImage() {

        val imagePath =
            _uiState.value.imagePath
                ?: return

        val file = File(imagePath)

        if (file.exists()) {
            file.delete()
        }
    }

    fun saveReport(

        weather: Weather,

        imagePath: String,

        originalSize: Long,

        compressedSize: Long,

        onSuccess: () -> Unit
    ) {

        if (_uiState.value.isSaving ||
            _uiState.value.isSaved
        ) {
            return
        }

        viewModelScope.launch {

            try {

                _uiState.value =
                    _uiState.value.copy(
                        isSaving = true,
//                        isSaved = true
                    )

                val report =
                    WeatherReportEntity(

                        cityName =
                        weather.cityName,

                        temperature =
                        weather.temperature,

                        condition =
                        weather.condition,

                        humidity =
                        weather.humidity,

                        windSpeed =
                        weather.windSpeed,

                        pressure =
                        weather.pressure,

                        notes =
                        _uiState.value.notes,

                        imagePath =imagePath,

                        originalImageSize =originalSize,

                        compressedImageSize =compressedSize,

                        timestamp =
                        System.currentTimeMillis()
                    )

                saveReportUseCase(report)

                savedStateHandle.remove<String>(
                    "notes"
                )

                savedStateHandle.remove<String>(
                    "imagePath"
                )

                savedStateHandle.remove<Long>(
                    "originalSize"
                )

                savedStateHandle.remove<Long>(
                    "compressedSize"
                )

                _uiState.value =
                    _uiState.value.copy(
                        isSaving = false,
                        isSaved = true
                    )

                onSuccess()

            } catch (e: Exception) {

                _uiState.value =
                    _uiState.value.copy(
                        isSaving = false,
                        error = e.message
                    )
            }
        }
    }
}