package com.example.weathersnap.domain.usecase

import com.example.weathersnap.data.local.WeatherReportEntity
import com.example.weathersnap.domain.repository.ReportRepository
import javax.inject.Inject

class GetReportsUseCase @Inject constructor(

    private val repository:
    ReportRepository

) {

    suspend operator fun invoke():
            List<WeatherReportEntity> {

        return repository.getReports()
    }
}