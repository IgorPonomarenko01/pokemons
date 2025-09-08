package com.example.pokemontestbyponomarenkoigor

import android.app.Application
import com.example.pokemontestbyponomarenkoigor.di.dataModule
import com.example.pokemontestbyponomarenkoigor.di.interactorModule
import com.example.pokemontestbyponomarenkoigor.di.repositoryModule
import com.example.pokemontestbyponomarenkoigor.di.viewModelModule
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import org.koin.android.ext.koin.androidContext
import org.koin.android.logger.AndroidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

class PokApp : Application() {

    val applicationScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@PokApp)
            logger(AndroidLogger(Level.DEBUG))
            modules(dataModule, interactorModule, repositoryModule, viewModelModule)
        }
    }

    override fun onTerminate() {
        super.onTerminate()
        applicationScope.cancel()
    }
}