package com.sheild.safety.data.location

import android.annotation.SuppressLint
import android.content.Context
import android.location.Location
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import android.os.Handler
import android.os.Looper

class LocationManager(context: Context) {

    private val fusedLocationClient =
        LocationServices.getFusedLocationProviderClient(context)

    @SuppressLint("MissingPermission")
    fun getCurrentLocation(
        onResult: (Location?) -> Unit
    ) {
        val cancellationTokenSource = CancellationTokenSource()
        val handler = Handler(Looper.getMainLooper())

        var completed = false

        fun finish(location: Location?) {
            if (!completed) {
                completed = true
                handler.removeCallbacksAndMessages(null)
                onResult(location)
            }
        }

        handler.postDelayed({
            cancellationTokenSource.cancel()
            finish(null)
        }, 10000L)

        try {
            fusedLocationClient.getCurrentLocation(
                Priority.PRIORITY_HIGH_ACCURACY,
                cancellationTokenSource.token
            )
                .addOnSuccessListener { location ->
                    finish(location)
                }
                .addOnFailureListener {
                    finish(null)
                }
        } catch (exception: SecurityException) {
            finish(null)
        } catch (exception: Exception) {
            finish(null)
        }
    }
}
