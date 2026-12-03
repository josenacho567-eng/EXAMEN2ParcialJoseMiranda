package com.example.examen2parcial.data.remote

import com.example.examen2parcial.BuildConfig
import java.util.concurrent.TimeUnit
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    const val BASE_URL_DUMMYJSON = "https://dummyjson.com/"
    const val BASE_URL_FRANKFURTER = "https://api.frankfurter.dev/"
    const val BASE_URL_JSONPLACEHOLDER = "https://jsonplaceholder.typicode.com/"

    private val retrofit by lazy {
        val cliente = OkHttpClient.Builder()
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(15, TimeUnit.SECONDS)
        if (BuildConfig.DEBUG) {
            cliente.addInterceptor(HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BASIC))
        }
        Retrofit.Builder()
            .baseUrl(BASE_URL_DUMMYJSON)
            .client(cliente.build())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val productos: DummyJsonApiService by lazy { retrofit.create(DummyJsonApiService::class.java) }
    val cambios: FrankfurterApiService by lazy { retrofit.create(FrankfurterApiService::class.java) }
    val publicaciones: JsonPlaceholderApiService by lazy { retrofit.create(JsonPlaceholderApiService::class.java) }
}
