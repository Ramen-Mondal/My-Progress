package com.example.imagesearchcleanarchitecture.domain.useCases

import com.example.imagesearchcleanarchitecture.data.repository.ImageRepoImpl
import com.example.imagesearchcleanarchitecture.domain.model.DomainModel
import com.example.imagesearchcleanarchitecture.domain.repository.ImagesRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class GetImagesUseCase {
    private val repository: ImagesRepository by lazy { ImageRepoImpl() }
    operator fun invoke(q:String) = flow<Result<List<DomainModel>>>{
        val response = repository.getImages(q)
        emit(response)
    }.catch {
        emit(Result.failure(it))
    }.flowOn(Dispatchers.IO)
}