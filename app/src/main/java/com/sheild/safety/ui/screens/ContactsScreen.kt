
package com.sheild.safety.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.sheild.safety.data.model.EmergencyContact
import com.sheild.safety.ui.theme.*
import com.sheild.safety.ui.viewmodel.ContactViewModel

@Composable
fun ContactsScreen(viewModel: ContactViewModel) {

    val contacts by viewModel.contacts.collectAsStateWithLifecycle()

    var showDialog by remember { mutableStateOf(false) }
    var editingContact by remember { mutableStateOf<EmergencyContact?>(null) }
    var message by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SheildBackground)
            .padding(horizontal = 20.dp)
    ) {

        Spacer(Modifier.height(25.dp))

        Text(
            "Your Safety Network",
            fontSize = 27.sp,
            fontWeight = FontWeight.Bold,
            color = SheildDarkText
        )

        Spacer(Modifier.height(6.dp))

        Text(
            "People you trust when you need help.",
            fontSize = 14.sp,
            color = SheildMuted
        )

        Spacer(Modifier.height(22.dp))

        // CONTACT COUNTER
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = SheildLightRose
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        "TRUSTED CONTACTS",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = SheildBurgundy,
                        letterSpacing = 1.sp
                    )

                    Spacer(Modifier.height(5.dp))

                    Text(
                        "${contacts.size} of 3 contacts added",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = SheildDarkText
                    )
                }

                Text(
                    "${contacts.size}/3",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = SheildBurgundy
                )
            }
        }

        Spacer(Modifier.height(20.dp))

        Text(
            "YOUR CONTACTS",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = SheildBurgundy,
            letterSpacing = 1.2.sp
        )

        Spacer(Modifier.height(12.dp))

        if (contacts.isEmpty()) {

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = SheildWhite
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        "♡",
                        fontSize = 40.sp,
                        color = SheildRose
                    )

                    Spacer(Modifier.height(10.dp))

                    Text(
                        "No trusted contacts yet",
                        fontWeight = FontWeight.SemiBold,
                        color = SheildDarkText
                    )

                    Spacer(Modifier.height(5.dp))

                    Text(
                        "Add someone you trust to your safety network.",
                        color = SheildMuted,
                        fontSize = 12.sp
                    )
                }
            }

        } else {

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                items(contacts, key = { it.id }) { contact ->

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

                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {

                                Box(
                                    modifier = Modifier
                                        .size(46.dp)
                                        .background(
                                            SheildLightRose,
                                            CircleShape
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        contact.name.firstOrNull()
                                            ?.uppercase() ?: "?",
                                        color = SheildBurgundy,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 19.sp
                                    )
                                }

                                Spacer(Modifier.width(12.dp))

                                Column(
                                    modifier = Modifier.weight(1f)
                                ) {

                                    Text(
                                        contact.name,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = SheildDarkText
                                    )

                                    Text(
                                        contact.relationship.ifBlank {
                                            "Trusted contact"
                                        },
                                        fontSize = 12.sp,
                                        color = SheildMuted
                                    )
                                }

                                Text(
                                    "PRIORITY ${contact.priority}",
                                    color = SheildBurgundy,
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Spacer(Modifier.height(12.dp))

                            Text(
                                contact.phoneNumber,
                                color = SheildDarkText,
                                fontSize = 14.sp
                            )

                            Spacer(Modifier.height(10.dp))

                            HorizontalDivider(color = SheildLightRose)

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.End
                            ) {

                                TextButton(
                                    onClick = {
                                        editingContact = contact
                                        showDialog = true
                                    }
                                ) {
                                    Text(
                                        "EDIT",
                                        color = SheildBurgundy
                                    )
                                }

                                TextButton(
                                    onClick = {
                                        viewModel.deleteContact(contact)
                                    }
                                ) {
                                    Text(
                                        "DELETE",
                                        color = SheildRose
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        if (message.isNotBlank()) {
            Text(
                message,
                color = SheildBurgundy,
                fontSize = 12.sp
            )
        }

        Spacer(Modifier.height(12.dp))

        Button(
            onClick = {
                editingContact = null
                message = ""
                showDialog = true
            },
            enabled = contacts.size < 3,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = SheildBurgundy
            )
        ) {
            Text(
                if (contacts.size < 3)
                    "+ ADD EMERGENCY CONTACT"
                else
                    "MAXIMUM CONTACTS REACHED",
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.height(20.dp))
    }

    if (showDialog) {

        ContactDialog(
            existingContact = editingContact,
            onDismiss = {
                showDialog = false
            },
            onSave = { name, phone, relationship ->

                if (editingContact == null) {

                    viewModel.addContact(
                        name,
                        phone,
                        relationship,
                        (contacts.maxOfOrNull { it.priority } ?: 0) + 1
                    ) { success ->

                        if (success) {
                            showDialog = false
                            message = ""
                        } else {
                            message = "Unable to add contact. Maximum is 3."
                        }
                    }

                } else {

                    viewModel.updateContact(
                        editingContact!!.copy(
                            name = name,
                            phoneNumber = phone,
                            relationship = relationship
                        )
                    )

                    showDialog = false
                }
            }
        )
    }
}

@Composable
private fun ContactDialog(
    existingContact: EmergencyContact?,
    onDismiss: () -> Unit,
    onSave: (String, String, String) -> Unit
) {

    var name by remember {
        mutableStateOf(existingContact?.name ?: "")
    }

    var phone by remember {
        mutableStateOf(existingContact?.phoneNumber ?: "")
    }

    var relationship by remember {
        mutableStateOf(existingContact?.relationship ?: "")
    }

    val validPhone = phone.filter {
        it.isDigit()
    }.length in 10..13

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = SheildBackground,

        title = {
            Text(
                if (existingContact == null)
                    "Add Trusted Contact"
                else
                    "Edit Contact",
                color = SheildBurgundy,
                fontWeight = FontWeight.Bold
            )
        },

        text = {
            Column {

                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Full name") },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = SheildDarkText,
                        unfocusedTextColor = SheildDarkText,
                        focusedLabelColor = SheildBurgundy,
                        unfocusedLabelColor = SheildMuted,
                        cursorColor = SheildBurgundy
                    )
                )

                Spacer(Modifier.height(8.dp))

                OutlinedTextField(
                    value = phone,
                    onValueChange = {
                        phone = it.filter { char ->
                            char.isDigit() ||
                                    char == '+' ||
                                    char == ' ' ||
                                    char == '-'
                        }
                    },
                    label = { Text("Phone number") },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = SheildDarkText,
                        unfocusedTextColor = SheildDarkText,
                        focusedLabelColor = SheildBurgundy,
                        unfocusedLabelColor = SheildMuted,
                        cursorColor = SheildBurgundy
                    )
                )

                if (phone.isNotBlank() && !validPhone) {
                    Text(
                        "Enter a valid phone number.",
                        color = SheildBurgundy,
                        fontSize = 11.sp
                    )
                }

                Spacer(Modifier.height(8.dp))

                OutlinedTextField(
                    value = relationship,
                    onValueChange = { relationship = it },
                    label = { Text("Relationship (optional)") },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = SheildDarkText,
                        unfocusedTextColor = SheildDarkText,
                        focusedLabelColor = SheildBurgundy,
                        unfocusedLabelColor = SheildMuted,
                        cursorColor = SheildBurgundy
                    )
                )
            }
        },

        confirmButton = {
            Button(
                enabled = name.isNotBlank() && validPhone,
                onClick = {
                    onSave(
                        name.trim(),
                        phone.trim(),
                        relationship.trim()
                    )
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = SheildBurgundy
                )
            ) {
                Text("SAVE CONTACT")
            }
        },

        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(
                    "CANCEL",
                    color = SheildMuted
                )
            }
        }
    )
}
