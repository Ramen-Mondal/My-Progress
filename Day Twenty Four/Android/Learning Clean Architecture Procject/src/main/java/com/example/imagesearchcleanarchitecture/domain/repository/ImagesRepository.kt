package com.example.imagesearchcleanarchitecture.domain.repository

import com.example.imagesearchcleanarchitecture.domain.model.DomainModel

interface ImagesRepository {
    suspend fun getImages(q: String) : Result<List<DomainModel>>
}