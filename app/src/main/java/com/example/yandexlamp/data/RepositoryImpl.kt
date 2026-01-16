package com.example.yandexlamp.data

import com.example.yandexlamp.data.api.BulbApi
import com.example.yandexlamp.domain.BulbRepository
import javax.inject.Inject

class BulbRepositoryImpl @Inject constructor(
    private val api: BulbApi
) : BulbRepository {

    override suspend fun turnOn(): Boolean {
        return try {
            api.turnOn().isSuccessful
        } catch (e: Exception) {
            false
        }
    }

    override suspend fun turnOff(): Boolean {
        return try {
            api.turnOff().isSuccessful
        } catch (e: Exception) {
            false
        }
    }

    override suspend fun setColor(color: String): Boolean {
        return try {
            api.setColor(color).isSuccessful
        } catch (e: Exception) {
            false
        }
    }

    override suspend fun setBrightness(level: Int): Boolean {
        return try {
            api.setBrightness(level.coerceIn(0, 100)).isSuccessful
        } catch (e: Exception) {
            false
        }
    }
}