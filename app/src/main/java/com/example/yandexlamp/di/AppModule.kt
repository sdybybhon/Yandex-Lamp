package com.example.yandexlamp.di

import com.example.yandexlamp.data.BulbRepositoryImpl
import com.example.yandexlamp.domain.BulbRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface AppModule {

    @Singleton
    @Binds
    fun bindBulbRepository(repositoryImpl: BulbRepositoryImpl): BulbRepository
}