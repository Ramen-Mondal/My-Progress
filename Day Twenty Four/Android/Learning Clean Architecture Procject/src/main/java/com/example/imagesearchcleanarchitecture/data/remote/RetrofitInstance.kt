package com.example.imagesearchcleanarchitecture.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

//https://pixabay.com/api/?key=52082534-17787d77e09b4d2e20a4c6304&q=yellow

object RetrofitInstance {

    fun getInstance(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://pixabay.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    fun getApiService(): ApiService{
        return getInstance().create(ApiService::class.java);
    }
}