
package com.sheild.safety.ui.components

import android.content.Intent
import android.net.Uri
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import com.sheild.safety.ui.theme.SheildBurgundy

@Composable
fun EmergencyCallButton() {
    val context = LocalContext.current

    Button(
        onClick = {
            val intent = Intent(
                Intent.ACTION_DIAL,
                Uri.parse("tel:112")
            )
            context.startActivity(intent)
        },
        colors = ButtonDefaults.buttonColors(
            containerColor = SheildBurgundy
        )
    ) {
        Text("CALL EMERGENCY SERVICES — 112")
    }
}
