package com.example.pokemontestbyponomarenkoigor.data.sorting

import android.content.SharedPreferences
import androidx.core.content.edit
import com.example.pokemontestbyponomarenkoigor.domain.sorting.SortRepository

class SortingRepositoryImpl(
    private val prefs: SharedPreferences
) : SortRepository {
    companion object {
        val DEFAULT_TYPE = SortingType.NUMBER
    }

    override fun setSorting(sortingType: SortingType) {
        prefs.edit {
            putString("sorting_last_state", sortingType.name)
        }
    }

    override fun getLastState(): SortingType {
        val name = prefs.getString("sorting_last_state", null) ?: return DEFAULT_TYPE
        return try {
            SortingType.valueOf(name)
        } catch (e: Exception) {
            DEFAULT_TYPE
        }
    }

}