package com.blueberryjoy.notes.utils

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.blueberryjoy.notes.notes.Notes
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.io.IOException

class SyncWorker(context: Context, params: WorkerParameters) : CoroutineWorker(context, params) {

    /*
     * Background network connectivity issue:
     *
     * - Normal timer: Scheduled tasks may run in the background without network
     *   access, even when the device has an active internet connection.
     *
     * - WorkManager: Provides network access when the task runs, but Clerk's
     *   internal connectivity check may incorrectly report no internet connection.
     *   As a result, Clerk.auth.getToken() fails to refresh the token and returns
     *   a ClerkResult.Failure.
     *
     * Therefore, although WorkManager can establish network connectivity for
     * background tasks, Clerk's token refresh may still fail due to its internal
     * connectivity detection.
     */

    override suspend fun doWork(): Result {
        return try {
            CoroutineScope(Dispatchers.IO).launch {
                Notes.getNotesFromApi()
            }
            Result.success()
        } catch (_: IOException) {
            Result.retry()
        } catch (_: Exception) {
            Result.failure()
        }
    }
}