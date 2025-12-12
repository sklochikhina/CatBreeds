package ru.nsu.klochikhina.catbreeds.model

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class Breed (
    val id: String,
    val name: String,
    @SerializedName("alt_names")
    val altNames: String?,
    val origin: String?,
    val weight: Weight?,
    val description: String?,
    val temperament: String?,
    @SerializedName("wikipedia_url")
    val wikipediaUrl: String?,
    val image: BreedImage?
) : Parcelable

@Parcelize
data class Weight (
    val metric: String
) : Parcelable

@Parcelize
data class BreedImage (
    var url: String?
) : Parcelable
