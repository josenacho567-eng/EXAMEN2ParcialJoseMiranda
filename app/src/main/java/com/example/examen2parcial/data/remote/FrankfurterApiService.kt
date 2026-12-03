package com.example.examen2parcial.data.remote

import retrofit2.http.GET

interface FrankfurterApiService {
    @GET(RetrofitClient.BASE_URL_FRANKFURTER + "v2/rates?base=USD&quotes=EUR,BOB")
    suspend fun cotizaciones(): List<TipoCambioDto>
}
