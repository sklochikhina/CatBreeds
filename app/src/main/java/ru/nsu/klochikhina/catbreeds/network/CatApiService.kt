package ru.nsu.klochikhina.catbreeds.network

import retrofit2.http.GET
import retrofit2.http.Query
import ru.nsu.klochikhina.catbreeds.model.Breed
import ru.nsu.klochikhina.catbreeds.model.BreedImage

interface CatApiService {

    @GET("breeds")
    suspend fun getBreeds(): List<Breed>

    @GET("images/search")
    suspend fun getImageForBreed(@Query("breed_ids") breedId: String): List<BreedImage>
}