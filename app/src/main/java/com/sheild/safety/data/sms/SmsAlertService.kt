package com.sheild.safety.data.sms

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.telephony.SmsManager
import androidx.core.content.ContextCompat

class SmsAlertService(private val context: Context) {

    fun sendAlert(
        phoneNumber: String,
        message: String
    ): Boolean {

        return try {
            val permissionGranted =
                ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.SEND_SMS
                ) == PackageManager.PERMISSION_GRANTED

            if (!permissionGranted) return false

            @Suppress("DEPRECATION")
            val smsManager = SmsManager.getDefault()

            val parts = smsManager.divideMessage(message)

            smsManager.sendMultipartTextMessage(
                phoneNumber,
                null,
                parts,
                null,
                null
            )

            // Submission accepted; delivery is not confirmed.
            true

        } catch (exception: Exception) {
            false
        }
    }
}
