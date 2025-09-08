package com.example.pokemontestbyponomarenkoigor.data.main

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [PokEntity::class], version = 1)
abstract class PoksDataBase : RoomDatabase() {

    abstract fun pokDao(): PokDao

    companion object {
        @Volatile
        private var INSTANCE: PoksDataBase? = null

        fun getDataBase(context: Context): PoksDataBase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    PoksDataBase::class.java,
                    "poks_dataBase"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}