package com.example.mykhuella

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitHuella {
    private const val BASE_URL = "https://chris95x-api-vista.hf.space" // URL de la API de Hugging Face
    val instance: HuellaApi by lazy {
        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        retrofit.create(HuellaApi::class.java)
    }
}