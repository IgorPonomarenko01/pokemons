package com.example.pokemontestbyponomarenkoigor.data.filter

import android.content.SharedPreferences
import androidx.core.content.edit
import com.example.pokemontestbyponomarenkoigor.domain.filter.FilterRepository
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class FilterRepositoryImpl(
    private val prefs: SharedPreferences,
    private val gson: Gson
) : FilterRepository {

    override fun setFilter(pokTypes: List<PokType>) {
        val jsonString = gson.toJson(pokTypes)
        prefs.edit {
            putString("filters_last_state", jsonString)
        }
    }

    override fun getLastFilterState(): List<PokType> {
        val jsonString = prefs.getString("filters_last_state", null) ?: return emptyList()
        return try {
            val type = object : TypeToken<List<PokType>>() {}.type
            gson.fromJson(jsonString, type) ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }

}