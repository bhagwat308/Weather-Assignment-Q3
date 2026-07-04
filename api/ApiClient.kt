package com.example.weatherassignment.api


import com.example.weatherassignment.utils.Constants
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {

    val api: ApiInterface by lazy {

        Retrofit.Builder()

            .baseUrl(Constants.BASE_URL)

            .addConverterFactory(
                GsonConverterFactory.create()
            )

            .build()

            .create(ApiInterface::class.java)

    }

}