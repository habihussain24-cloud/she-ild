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
fun PoliceStationButton() {

    val context = LocalContext.current

    Button(
        onClick = {
            try {
                val uri = Uri.parse(
                    "geo:0,0?q=police%20stations%20near%20me"
                )

                val intent = Intent(Intent.ACTION_VIEW, uri)
                context.startActivity(intent)

            } catch (exception: Exception) {

                val webIntent = Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse(
                        "https://www.google.com/maps/search/police+stations+near+me"
                    )
                )

                context.startActivity(webIntent)
            }
        },
        colors = ButtonDefaults.buttonColors(
            containerColor = SheildBurgundy
        )
    ) {
        Text("FIND NEAREST POLICE STATION")
    }
}
