package com.example.weathersnap.domain.repository

import com.example.weathersnap.data.local.WeatherReportDao
import com.example.weathersnap.data.local.WeatherReportEntity
import javax.inject.Inject

class ReportRepositoryImpl @Inject constructor(

    private val dao: WeatherReportDao

) : ReportRepository {

    override suspend fun saveReport(
        report: WeatherReportEntity
    ) {

        dao.insertReport(report)
    }

    override suspend fun getReports():
            List<WeatherReportEntity> {

        return dao.getReports()
    }
}