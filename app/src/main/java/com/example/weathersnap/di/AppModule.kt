package com.example.weathersnap.di

import android.content.Context
import androidx.room.Room
import com.example.weathersnap.data.local.WeatherDatabase
import com.example.weathersnap.data.local.WeatherReportDao
import com.example.weathersnap.data.remote.WeatherApi
import com.example.weathersnap.domain.repository.WeatherRepository
import com.example.weathersnap.data.repository.WeatherRepositoryImpl
import com.example.weathersnap.domain.repository.ReportRepository
import com.example.weathersnap.domain.repository.ReportRepositoryImpl
import com.example.weathersnap.utils.Constants
import com.google.gson.Gson
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideLoggingInterceptor(): HttpLoggingInterceptor {

        return HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
    }

    @Provides
    @Singleton
    fun provideOkHttp(
        interceptor: HttpLoggingInterceptor
    ): OkHttpClient {

        return OkHttpClient.Builder()
            .addInterceptor(interceptor)
            .build()
    }

    @Provides
    @Singleton
    @Named("geo")
    fun provideGeoRetrofit(
        client: OkHttpClient
    ): Retrofit {

        return Retrofit.Builder()
            .baseUrl(Constants.GEOCODING_BASE_URL)
            .client(client)
            .addConverterFactory(
                GsonConverterFactory.create(Gson())
            )
            .build()
    }

    @Provides
    @Singleton
    @Named("weather")
    fun provideWeatherRetrofit(
        client: OkHttpClient
    ): Retrofit {

        return Retrofit.Builder()
            .baseUrl(Constants.WEATHER_BASE_URL)
            .client(client)
            .addConverterFactory(
                GsonConverterFactory.create(Gson())
            )
            .build()
    }

    @Provides
    @Singleton
    @Named("geo")
    fun provideGeoApi(
        @Named("geo")
        retrofit: Retrofit
    ): WeatherApi {

        return retrofit.create(WeatherApi::class.java)
    }

    @Provides
    @Singleton
    @Named("weather")
    fun provideWeatherApi(
        @Named("weather")
        retrofit: Retrofit
    ): WeatherApi {

        return retrofit.create(WeatherApi::class.java)
    }

    @Provides
    @Singleton
    fun provideWeatherRepository(
        @Named("geo")
        geoApi: WeatherApi,

        @Named("weather")
        weatherApi: WeatherApi

    ): WeatherRepository {

        return WeatherRepositoryImpl(
            geoApi = geoApi,
            weatherApi = weatherApi
        )
    }


    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext
        context: Context
    ): WeatherDatabase {

        return Room.databaseBuilder(
            context,
            WeatherDatabase::class.java,
            "weather_database"
        ).build()
    }

    @Provides
    @Singleton
    fun provideWeatherDao(
        database: WeatherDatabase
    ): WeatherReportDao {

        return database.weatherReportDao()
    }

    @Provides
    @Singleton
    fun provideReportRepository(
        dao: WeatherReportDao
    ): ReportRepository {

        return ReportRepositoryImpl(dao)
    }

}