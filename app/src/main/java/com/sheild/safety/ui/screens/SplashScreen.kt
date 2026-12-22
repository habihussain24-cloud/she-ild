
package com.sheild.safety.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sheild.safety.R
import com.sheild.safety.ui.theme.*

@Composable
fun SplashScreen() {

    var animationStarted by remember {
        mutableStateOf(false)
    }

    val alpha by animateFloatAsState(
        targetValue = if (animationStarted) 1f else 0f,
        animationSpec = tween(durationMillis = 1200),
        label = "logoFade"
    )

    val scale by animateFloatAsState(
        targetValue = if (animationStarted) 1f else 0.85f,
        animationSpec = tween(durationMillis = 1200),
        label = "logoScale"
    )

    LaunchedEffect(Unit) {
        animationStarted = true
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SheildBackground)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Image(
            painter = painterResource(R.drawable.sheild_logo),
            contentDescription = "SHE-ILD women safety logo",
            modifier = Modifier
                .fillMaxWidth()
                .height(280.dp)
                .alpha(alpha)
                .scale(scale),
            contentScale = ContentScale.Fit
        )

        Spacer(Modifier.height(20.dp))

        Text(
            "YOUR SAFETY. YOUR STRENGTH.",
            color = SheildBurgundy,
            fontSize = 13.sp,
            letterSpacing = 2.sp,
            modifier = Modifier.alpha(alpha)
        )
    }
}
