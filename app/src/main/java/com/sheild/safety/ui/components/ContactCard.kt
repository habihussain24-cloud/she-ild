
package com.sheild.safety.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import com.sheild.safety.ui.theme.*

@Composable
fun ContactCard(
    name: String,
    subtitle: String = "Emergency contact"
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = SheildWhite
        )
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(SheildLightRose, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "♡",
                    color = SheildBurgundy,
                    fontSize = 22.sp
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text(
                    text = name,
                    color = SheildDarkText,
                    fontWeight = FontWeight.SemiBold
                )

                Text(
                    text = subtitle,
                    color = SheildMuted,
                    fontSize = 12.sp
                )
            }
        }
    }
}
