package com.blueberryjoy.notes

import android.app.Application
import android.content.Context
import androidx.work.Constraints
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.NetworkType
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.blueberryjoy.notes.utils.SyncWorker
import com.clerk.api.Clerk
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import java.util.concurrent.TimeUnit

class App : Application() {
    val publishableKey: String = "pk_live_Y2xlcmsubm90ZXMuYmJqZGV2LmNvbSQ"
    //val publishableKey: String="pk_test_b3Blbi1ib2FyLTc0LmNsZXJrLmFjY291bnRzLmRldiQ"

    val appScope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    companion object {
        private lateinit var instance: App

        fun getInstance(): App = instance
    }

    override fun onCreate() {
        super.onCreate()
        Clerk.initialize(context = this, publishableKey = publishableKey)
        instance = this
        //scheduleSync()
    }

    fun getContext(): Context = this

    fun scheduleSync() {
        val constraints =
            Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()

        val syncRequest =
            PeriodicWorkRequestBuilder<SyncWorker>(15, TimeUnit.MINUTES).setConstraints(constraints)
                .build()

        WorkManager.getInstance(this)
            .enqueueUniquePeriodicWork("note_sync", ExistingPeriodicWorkPolicy.KEEP, syncRequest)
    }
}