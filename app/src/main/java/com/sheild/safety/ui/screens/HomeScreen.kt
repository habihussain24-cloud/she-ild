package com.sheild.safety.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sheild.safety.R
import com.sheild.safety.data.location.LocationManager
import com.sheild.safety.ui.components.*
import com.sheild.safety.ui.theme.*
import com.sheild.safety.ui.viewmodel.EmergencyViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun HomeScreen(emergencyViewModel: EmergencyViewModel) {

    var locationText by remember {
        mutableStateOf("Getting your location...")
    }

    var alertStatus by remember { mutableStateOf("") }

    var policeDemoStatus by remember {
        mutableStateOf("Ready for demonstration")
    }

    var pendingSos by remember { mutableStateOf(false) }
    var isSending by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    val locationManager = remember(context) {
        LocationManager(context)
    }

    // Send emergency SMS to trusted contacts.
    val sendEmergencyAlert: (Double?, Double?) -> Unit = { lat, lon ->

        pendingSos = false

        emergencyViewModel.prepareEmergencyAlert(
            latitude = lat,
            longitude = lon
        ) { result ->
            alertStatus = result
            isSending = false
        }
    }

    // Request location permission and retrieve GPS.
    val permissionRequest = rememberLocationPermission { granted ->

        if (granted) {

            locationText = "Getting your location..."

            locationManager.getCurrentLocation { location ->

                if (location != null) {

                    locationText =
                        "Latitude: ${location.latitude}\nLongitude: ${location.longitude}"

                } else {
                    locationText = "Unable to retrieve location."
                }

                if (pendingSos) {
                    sendEmergencyAlert(
                        location?.latitude,
                        location?.longitude
                    )
                }
            }

        } else {

            locationText = "Location permission denied."

            if (pendingSos) {
                sendEmergencyAlert(null, null)
            }
        }
    }

    // Automatically retrieve location when HomeScreen opens.
    LaunchedEffect(Unit) {
        permissionRequest()
    }

    // Request SMS permission before activating SOS.
    val smsPermissionRequest = rememberSmsPermission { granted ->

        if (granted) {

            isSending = true
            pendingSos = true
            alertStatus = "Processing emergency alert..."

            // Police integration demonstration only.
            policeDemoStatus = "Demonstrating police alert process..."

            scope.launch {
                delay(1500)
                policeDemoStatus =
                    "Demo completed. No SMS was sent to police."
            }

            // Retrieve fresh location before sending SMS.
            permissionRequest()

        } else {
            alertStatus = "SMS permission denied. No messages were sent."
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = SheildBackground
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 22.dp)
        ) {

            Spacer(Modifier.height(18.dp))

            // HEADER
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Image(
                    painter = painterResource(R.drawable.sheild_logo),
                    contentDescription = "SHE-ILD logo",
                    modifier = Modifier.size(76.dp),
                    contentScale = ContentScale.Fit
                )

                Spacer(Modifier.width(12.dp))

                Column {

                    Text(
                        "SHE-ILD",
                        fontSize = 23.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = SheildBurgundy,
                        letterSpacing = 2.sp
                    )

                    Text(
                        "CARRY SAFETY. CARRY CONFIDENCE.",
                        fontSize = 9.sp,
                        color = SheildDarkText,
                        letterSpacing = 1.sp
                    )
                }
            }

            Spacer(Modifier.height(25.dp))

            Text(
                "Your safety matters.",
                fontSize = 27.sp,
                fontWeight = FontWeight.Bold,
                color = SheildDarkText
            )

            Spacer(Modifier.height(5.dp))

            Text(
                "Feel safer, wherever life takes you.",
                fontSize = 14.sp,
                color = SheildMuted
            )

            Spacer(Modifier.height(25.dp))

            // ONE-TAP SOS
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(26.dp),
                colors = CardDefaults.cardColors(
                    containerColor = SheildLightRose
                )
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 25.dp, horizontal = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        "NEED IMMEDIATE HELP?",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.5.sp,
                        color = SheildBurgundy
                    )

                    Spacer(Modifier.height(20.dp))

                    SosButton(
                        onClick = {
                            if (!isSending) {
                                smsPermissionRequest()
                            }
                        }
                    )

                    Spacer(Modifier.height(14.dp))

                    Text(
                        if (isSending)
                            "Emergency alert is processing..."
                        else
                            "Tap once to activate emergency SOS",
                        fontSize = 12.sp,
                        color = SheildDarkText
                    )
                }
            }

            Spacer(Modifier.height(22.dp))

            // EMERGENCY SERVICES
            SectionHeading("EMERGENCY SERVICES")

            Spacer(Modifier.height(12.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = SheildWhite
                ),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {

                Column(Modifier.padding(14.dp)) {

                    Text(
                        "Emergency helpline",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = SheildDarkText
                    )

                    Spacer(Modifier.height(4.dp))

                    Text(
                        "Contact India's emergency response number.",
                        fontSize = 12.sp,
                        color = SheildMuted
                    )

                    Spacer(Modifier.height(10.dp))

                    EmergencyCallButton()
                }
            }

            Spacer(Modifier.height(12.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = SheildWhite
                ),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {

                Column(Modifier.padding(14.dp)) {

                    Text(
                        "Nearby police stations",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = SheildDarkText
                    )

                    Spacer(Modifier.height(4.dp))

                    Text(
                        "Find nearby police stations using Maps.",
                        fontSize = 12.sp,
                        color = SheildMuted
                    )

                    Spacer(Modifier.height(10.dp))

                    PoliceStationButton()
                }
            }

            Spacer(Modifier.height(12.dp))

            // POLICE SIMULATION
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = SheildLightRose
                )
            ) {

                Column(Modifier.padding(16.dp)) {

                    Text(
                        "POLICE ALERT INTEGRATION",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = SheildBurgundy
                    )

                    Spacer(Modifier.height(8.dp))

                    Text(
                        policeDemoStatus,
                        fontSize = 13.sp,
                        color = SheildDarkText
                    )

                    Spacer(Modifier.height(5.dp))

                    Text(
                        "Prototype demonstration only. No police SMS is sent.",
                        fontSize = 10.sp,
                        color = SheildMuted
                    )
                }
            }

            Spacer(Modifier.height(22.dp))

            // SAFETY NETWORK
            SectionHeading("YOUR SAFETY NETWORK")

            Spacer(Modifier.height(12.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = SheildWhite
                ),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .background(SheildLightRose, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "♡",
                            color = SheildBurgundy,
                            fontSize = 25.sp
                        )
                    }

                    Spacer(Modifier.width(12.dp))

                    Column {

                        Text(
                            "Trusted contacts",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = SheildDarkText
                        )

                        Text(
                            "Manage your emergency contacts in Contacts.",
                            fontSize = 11.sp,
                            color = SheildMuted
                        )
                    }
                }
            }

            Spacer(Modifier.height(22.dp))

            // LOCATION
            SectionHeading("YOUR LOCATION")

            Spacer(Modifier.height(12.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = SheildWhite
                ),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        "Current location",
                        fontWeight = FontWeight.SemiBold,
                        color = SheildDarkText,
                        fontSize = 15.sp
                    )

                    Spacer(Modifier.height(8.dp))

                    Text(
                        locationText,
                        color = SheildDarkText,
                        fontSize = 13.sp
                    )
                }
            }

            // ALERT STATUS
            if (alertStatus.isNotBlank()) {

                Spacer(Modifier.height(18.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = SheildLightRose
                    ),
                    shape = RoundedCornerShape(14.dp)
                ) {

                    Text(
                        alertStatus,
                        modifier = Modifier.padding(16.dp),
                        color = SheildDarkText,
                        fontSize = 13.sp
                    )
                }
            }

            Spacer(Modifier.height(30.dp))

            Text(
                "SHE-ILD • YOUR SAFETY, YOUR STRENGTH",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 15.dp),
                color = SheildMuted,
                fontSize = 10.sp,
                letterSpacing = 1.sp
            )
        }
    }
}

@Composable
private fun SectionHeading(title: String) {
    Text(
        title,
        fontSize = 12.sp,
        fontWeight = FontWeight.Bold,
        color = SheildBurgundy,
        letterSpacing = 1.4.sp
    )
}
