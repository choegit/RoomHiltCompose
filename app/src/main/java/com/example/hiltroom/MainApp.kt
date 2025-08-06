package com.example.hiltroom

import android.app.Application
import androidx.room.Room
import com.example.hiltroom.db.TodoDatabase
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class MainApp: Application() {

    companion object {
        lateinit var todoDatabase: TodoDatabase
    }

    override fun onCreate() {
        super.onCreate()

//        todoDatabase = Room.databaseBuilder(
//            applicationContext,
//            TodoDatabase::class.java,
//            name = TodoDatabase.NAME
//        ).build()
    }
}