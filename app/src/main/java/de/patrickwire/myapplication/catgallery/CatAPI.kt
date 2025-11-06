package de.patrickwire.myapplication.catgallery

import retrofit2.http.GET
import retrofit2.http.Query

interface CatAPI {
    @GET("images/search")
    suspend fun getCats(@Query("limit") limit: Int = 20): List<Cat>
}
