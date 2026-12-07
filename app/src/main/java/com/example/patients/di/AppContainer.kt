
package com.example.patients.di

import android.content.Context
import com.example.patients.data.local.UserPreferencesRepository
import com.example.patients.data.local.dataStore
import com.example.patients.data.remote.PatientApi
import com.example.patients.data.repository.PatientRepository
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import java.util.concurrent.TimeUnit

private const val BASE_URL = "http://localhost:5050/api/"

class AppContainer(private val context: Context) {

    // Configuration JSON
    private val json = Json {
        ignoreUnknownKeys = true
    }

    // Configuration HTTP
    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(
            HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            }
        )
        .connectTimeout(10, TimeUnit.SECONDS)
        .build()

    // Configuration Retrofit
    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(
            json.asConverterFactory("application/json".toMediaType())
        )
        .build()

    // API Patients
    private val patientApi: PatientApi =
        retrofit.create(PatientApi::class.java)

    // Repository Patients (existant)
    val patientRepository = PatientRepository(patientApi, json)

    // Repository Preferences DataStore (nouveau)
    val userPreferencesRepository by lazy {
        UserPreferencesRepository(context.dataStore)
    }
}
