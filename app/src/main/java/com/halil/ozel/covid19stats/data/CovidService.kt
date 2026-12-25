package com.halil.ozel.covid19stats.data

import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.http.GET

/** The open API of disease.sh. It needs no key. */
interface CovidService {
    @GET("countries")
    suspend fun countries(): List<Country>

    companion object {
        private val json = Json {
            ignoreUnknownKeys = true
            coerceInputValues = true
        }

        fun create(baseUrl: String = "https://disease.sh/v3/covid-19/"): CovidService = Retrofit.Builder()
            .baseUrl(baseUrl)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
            .create(CovidService::class.java)
    }
}
