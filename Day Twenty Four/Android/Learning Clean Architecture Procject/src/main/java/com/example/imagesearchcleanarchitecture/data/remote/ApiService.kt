package com.example.imagesearchcleanarchitecture.data.remote

import com.example.imagesearchcleanarchitecture.data.model.PixabayResponse
import retrofit2.http.GET
import retrofit2.http.Query

//https://pixabay.com/api/?key=52082534-17787d77e09b4d2e20a4c6304&q=yellow

interface ApiService {
    @GET("api/")
    suspend fun getImages(
        @Query("key") key: String = "52082534-17787d77e09b4d2e20a4c6304",
        @Query("q") query: String
    ) : PixabayResponse
}