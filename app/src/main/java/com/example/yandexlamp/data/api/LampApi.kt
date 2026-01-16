package com.example.yandexlamp.data.api

import retrofit2.Response
import retrofit2.http.POST
import retrofit2.http.Query

interface BulbApi {
    @POST("/state/on")
    suspend fun turnOn(): Response<Unit>

    @POST("/state/off")
    suspend fun turnOff(): Response<Unit>

    @POST("/color/")
    suspend fun setColor(@Query("color") color: String): Response<Unit>

    @POST("/brightness/")
    suspend fun setBrightness(@Query("level") level: Int): Response<Unit>
}