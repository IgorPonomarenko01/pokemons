package com.example.pokemontestbyponomarenkoigor

import android.content.SharedPreferences
import com.example.pokemontestbyponomarenkoigor.data.sorting.SortingRepositoryImpl
import com.example.pokemontestbyponomarenkoigor.data.sorting.SortingType
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class SortingRepositoryImplTest {
    private lateinit var prefs: SharedPreferences
    private lateinit var prefsEditor: SharedPreferences.Editor
    private lateinit var repository: SortingRepositoryImpl

    @Before
    fun setUp() {
        prefs = mockk(relaxed = true)
        prefsEditor = mockk(relaxed = true)
        repository = SortingRepositoryImpl(prefs)

        every { prefs.edit() } returns prefsEditor
        every { prefsEditor.putString(any(), any()) } returns prefsEditor
    }

    @Test
    fun `setSorting should save sorting type name to prefs`() {
        val testSortingType = SortingType.NAME

        repository.setSorting(testSortingType)

        verify { prefsEditor.putString("sorting_last_state", "NAME") }
        verify { prefsEditor.apply() }
    }

    @Test
    fun `getLastState should return DEFAULT_TYPE when no saved data`() {
        every { prefs.getString("sorting_last_state", null) } returns null

        val result = repository.getLastState()

        assertEquals(SortingType.NUMBER, result)
    }

    @Test
    fun `getLastState should return saved sorting type when valid data exists`() {
        every { prefs.getString("sorting_last_state", null) } returns "NAME"

        val result = repository.getLastState()

        assertEquals(SortingType.NAME, result)
    }

    @Test
    fun `getLastState should return DEFAULT_TYPE when invalid data exists`() {
        every { prefs.getString("sorting_last_state", null) } returns "INVALID_TYPE"

        val result = repository.getLastState()

        assertEquals(SortingType.NUMBER, result)
    }

    @Test
    fun `getLastState should return DEFAULT_TYPE when exception occurs`() {
        every { prefs.getString("sorting_last_state", null) } returns "NAME"
        every { prefs.getString("sorting_last_state", null) } returns "NON_EXISTENT_TYPE"

        val result = repository.getLastState()

        assertEquals(SortingType.NUMBER, result)
    }

    @Test
    fun `DEFAULT_TYPE should be NUMBER`() {
        val defaultType = SortingRepositoryImpl.DEFAULT_TYPE

        assertEquals(SortingType.NUMBER, defaultType)
    }
}