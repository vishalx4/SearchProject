package com.example.searchproject

import android.app.Application
import dagger.hilt.android.HiltAndroidApp


@HiltAndroidApp // triggers Hilt's code generation
class SearchApplication: Application() {

    override fun onCreate() {
        super.onCreate()
    }

}