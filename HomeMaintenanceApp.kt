package com.example.homemaintenance

import android.app.Application
import android.content.Context
import androidx.room.Room
import com.example.homemaintenance.data.AppDatabase
import com.example.homemaintenance.data.MaintenanceRepository
import com.example.homemaintenance.data.UserPrefs
import com.example.homemaintenance.notify.NotificationHelper
import com.example.homemaintenance.notify.ReminderScheduler

/** Simple manual dependency container (no DI library needed). */
class AppContainer(context: Context) {
    val db: AppDatabase = Room.databaseBuilder(context, AppDatabase::class.java, "home_maintenance.db").build()
    val prefs = UserPrefs(context)
    val scheduler = ReminderScheduler(context)
    val repository = MaintenanceRepository(db, prefs, scheduler)
}

class HomeMaintenanceApp : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
        NotificationHelper.createChannel(this)
    }
}
