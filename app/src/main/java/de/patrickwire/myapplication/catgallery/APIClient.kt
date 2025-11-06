package de.patrickwire.myapplication.catgallery

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object APIClient {
    val catApi: CatAPI by lazy {
        Retrofit.Builder().baseUrl("https://api.thecatapi.com/v1/")
            .addConverterFactory(GsonConverterFactory.create())
            .build().create(
                CatAPI::class.java
            )
    }
}