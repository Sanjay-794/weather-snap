package com.example.weathersnap.domain.usecase

import com.example.weathersnap.data.local.WeatherReportEntity
import com.example.weathersnap.domain.repository.ReportRepository
import javax.inject.Inject

class SaveReportUseCase @Inject constructor(

    private val repository:
    ReportRepository

) {

    suspend operator fun invoke(
        report: WeatherReportEntity
    ) {

        repository.saveReport(report)
    }
}