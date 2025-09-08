package com.example.pokemontestbyponomarenkoigor.di

import android.content.Context
import android.content.SharedPreferences
import com.example.pokemontestbyponomarenkoigor.data.main.NetworkClient
import com.example.pokemontestbyponomarenkoigor.data.main.PokApi
import com.example.pokemontestbyponomarenkoigor.data.main.PoksDataBase
import com.example.pokemontestbyponomarenkoigor.data.main.RetrofitNetworkClient
import com.example.pokemontestbyponomarenkoigor.data.main.utils.NetworkUtils
import com.google.gson.Gson
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

val dataModule = module {
    single<SharedPreferences> {
        get<Context>().getSharedPreferences("my_prefs", Context.MODE_PRIVATE)
    }
    single { NetworkUtils(context = get()) }
    single {
        Retrofit.Builder()
            .baseUrl("https://pokeapi.co/api/v2/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
    single { Gson() }
    single<PokApi> {
        get<Retrofit>().create(PokApi::class.java)
    }
    single<NetworkClient> {
        RetrofitNetworkClient(pokApi = get())
    }
    single { PoksDataBase.getDataBase(context = get()) }
    single { get<PoksDataBase>().pokDao() }

}