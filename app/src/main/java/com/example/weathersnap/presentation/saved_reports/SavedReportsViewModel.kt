package com.example.weathersnap.presentation.saved_reports

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weathersnap.data.local.WeatherReportEntity
import com.example.weathersnap.domain.usecase.GetReportsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SavedReportsViewModel @Inject constructor(

    private val getReportsUseCase:
    GetReportsUseCase

) : ViewModel() {

    private val _reports =
        MutableStateFlow<List<WeatherReportEntity>>(
            emptyList()
        )

    val reports:
            StateFlow<List<WeatherReportEntity>> =
        _reports.asStateFlow()

    init {

        loadReports()
    }

    private fun loadReports() {

        viewModelScope.launch {

            _reports.value =
                getReportsUseCase()
        }
    }
}