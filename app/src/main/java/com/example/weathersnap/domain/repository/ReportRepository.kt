package com.example.weathersnap.domain.repository

import com.example.weathersnap.data.local.WeatherReportEntity

interface ReportRepository {

    suspend fun saveReport(
        report: WeatherReportEntity
    )

    suspend fun getReports():
            List<WeatherReportEntity>
}