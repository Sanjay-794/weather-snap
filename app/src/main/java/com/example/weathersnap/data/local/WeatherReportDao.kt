package com.example.weathersnap.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import retrofit2.http.Query

@Dao
interface WeatherReportDao {

    @Insert(
        onConflict =
        OnConflictStrategy.REPLACE
    )
    suspend fun insertReport(
        report: WeatherReportEntity
    )

    @androidx.room.Query(
        "SELECT * FROM weather_reports ORDER BY timestamp DESC"
    )
    suspend fun getReports():
            List<WeatherReportEntity>
}