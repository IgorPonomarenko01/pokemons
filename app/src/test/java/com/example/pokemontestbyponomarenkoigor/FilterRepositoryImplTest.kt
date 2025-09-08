package com.example.pokemontestbyponomarenkoigor

import android.content.SharedPreferences
import com.example.pokemontestbyponomarenkoigor.data.filter.FilterRepositoryImpl
import com.example.pokemontestbyponomarenkoigor.data.filter.PokType
import com.google.gson.Gson
import io.mockk.MockKAnnotations
import io.mockk.Runs
import io.mockk.every
import io.mockk.impl.annotations.MockK
import io.mockk.just
import io.mockk.mockk
import io.mockk.verify
import org.junit.Before
import org.junit.Test


class FilterRepositoryImplTest {
    @MockK
    lateinit var prefs: SharedPreferences
    @MockK
    lateinit var editor: SharedPreferences.Editor
    @MockK
    lateinit var gson: Gson

    private lateinit var repository: FilterRepositoryImpl

    @Before
    fun setUp() {
        MockKAnnotations.init(this, relaxUnitFun = true)
        repository = FilterRepositoryImpl(prefs, gson)
    }

    @Test
    fun `setFilter should save json string to prefs`() {
        every { prefs.edit() } returns editor
        every { editor.putString(any(), any()) } returns editor
        every { editor.apply() } just Runs

        val filters = listOf(
            mockk<PokType>(relaxed = true).apply {
                every { typeName } returns "fire"
                every { color } returns "#FF4422"
            })
        val jsonString = "[{\"typeName\":\"fire\",\"color\":\"#FF4422\"}]"

        every { gson.toJson(any<List<PokType>>()) } returns jsonString

        repository.setFilter(filters)

        verify { editor.putString("filters_last_state", jsonString) }
        verify { editor.apply() }
    }

}