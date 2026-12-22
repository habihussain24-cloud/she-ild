package com.sheild.safety.ui.components

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat

@Composable
fun rememberSmsPermission(
    onPermissionResult: (Boolean) -> Unit
): () -> Unit {

    val context = LocalContext.current
    val currentOnPermissionResult = rememberUpdatedState(onPermissionResult)

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        currentOnPermissionResult.value(granted)
    }

    return remember(context, launcher) {
        {
            val granted = ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.SEND_SMS
            ) == PackageManager.PERMISSION_GRANTED

            if (granted) {
                currentOnPermissionResult.value(true)
            } else {
                launcher.launch(Manifest.permission.SEND_SMS)
            }
        }
    }
}
