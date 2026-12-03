package com.example.examen2parcial.data.remote

import retrofit2.http.GET

interface DummyJsonApiService {
    @GET("products")
    suspend fun productos(): PaginaProductosDto
}
