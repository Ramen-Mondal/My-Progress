package com.example.imagesearchcleanarchitecture.data.repository

import com.example.imagesearchcleanarchitecture.data.remote.RetrofitInstance
import com.example.imagesearchcleanarchitecture.domain.model.DomainModel
import com.example.imagesearchcleanarchitecture.domain.repository.ImagesRepository

class ImageRepoImpl : ImagesRepository {
    private val apiService by lazy { RetrofitInstance.getApiService() }
    override suspend fun getImages(q: String): Result<List<DomainModel>> {
        return try{
            val response = apiService.getImages(query = q)
            val listOfDomainModel = response.hits.map{
                DomainModel(imageUrl = it.largeImageURL)
            }
            Result.success(listOfDomainModel)

        }catch (e: Exception){
            Result.failure(e)
        }
    }
}