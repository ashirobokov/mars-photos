package ru.ashirobokov.marsphotos

import android.app.Application
import ru.ashirobokov.marsphotos.data.AppContainer
import ru.ashirobokov.marsphotos.data.DefaultAppContainer

class MarsPhotosApplication : Application() {
    lateinit var container: AppContainer
    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer()
    }
}