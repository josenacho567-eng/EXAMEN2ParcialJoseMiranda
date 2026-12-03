package com.example.examen2parcial.data.remote

import retrofit2.http.GET

interface JsonPlaceholderApiService {
    @GET(RetrofitClient.BASE_URL_JSONPLACEHOLDER + "posts")
    suspend fun publicaciones(): List<PublicacionDto>
}
