package com.example.yandexlamp.domain

interface BulbRepository {
    suspend fun turnOn(): Boolean
    suspend fun turnOff(): Boolean
    suspend fun setColor(color: String): Boolean
    suspend fun setBrightness(level: Int): Boolean
}