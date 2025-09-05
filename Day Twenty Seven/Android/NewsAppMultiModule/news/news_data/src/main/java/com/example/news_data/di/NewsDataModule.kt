package com.example.news_data.di

import com.example.news_data.network.NewsApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import retrofit2.Retrofit
import retrofit2.create

@InstallIn
@Module
object NewsDataModule {
    @Provides
    fun provideNewsApiService(retrofit: Retrofit): NewsApiService{
        return retrofit.create(NewsApiService::class.java)
    }
}