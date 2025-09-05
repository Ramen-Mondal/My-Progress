package com.example.news_data.network

import com.example.common_utils.Constants
import com.example.news_data.model.NewsResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApiService {
//    https://newsapi.org/v2/top-headlines?country=us&category=business&apiKey=640f0bca057e475987ea002c976527e5

    @GET("top-headline")
    suspend fun getNewsArticle(
        @Query("country") country: String,
        @Query("category") category: String = Constants.CATEGORY,
        @Query("apiKey") apiKey: String = Constants.API_KEY
    ): NewsResponse
}