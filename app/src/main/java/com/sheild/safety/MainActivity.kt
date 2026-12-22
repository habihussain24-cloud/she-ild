
package com.sheild.safety

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.lifecycle.ViewModelProvider
import com.sheild.safety.data.database.SheildDatabase
import com.sheild.safety.data.repository.AlertRepository
import com.sheild.safety.data.repository.ContactRepository
import com.sheild.safety.data.sms.SmsAlertService
import com.sheild.safety.ui.navigation.SheildApp
import com.sheild.safety.ui.screens.SplashScreen
import com.sheild.safety.ui.theme.SheildTheme
import com.sheild.safety.ui.viewmodel.*

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = SheildDatabase.getDatabase(applicationContext)

        val contactRepository = ContactRepository(database.contactDao())
        val alertRepository = AlertRepository(database.alertDao())

        val smsAlertService = SmsAlertService(applicationContext)

        val contactViewModel = ViewModelProvider(
            this,
            ContactViewModelFactory(contactRepository)
        )[ContactViewModel::class.java]

        val emergencyViewModel = ViewModelProvider(
            this,
            EmergencyViewModelFactory(
                alertRepository,
                contactRepository,
                smsAlertService
            )
        )[EmergencyViewModel::class.java]

        setContent {
            SheildTheme {
                var showSplash by remember { mutableStateOf(true) }

                LaunchedEffect(Unit) {
                    kotlinx.coroutines.delay(2500)
                    showSplash = false
                }

                if (showSplash) {
                    SplashScreen()
                } else {
                    SheildApp(
                        contactViewModel = contactViewModel,
                        emergencyViewModel = emergencyViewModel
                    )
                }
            }
        }
    }
}
