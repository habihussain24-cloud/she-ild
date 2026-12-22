# SHE-ILD 🛡️
### Your Safety. Your Connection. Your Lifeline.

SHE-ILD is an Android-based personal safety application designed to help users quickly notify their trusted emergency contacts during an emergency.

With a one-tap SOS feature, GPS-based location sharing, and emergency assistance shortcuts, SHE-ILD aims to make requesting help simpler and faster.

## ✨ Features

- **One-Tap SOS:** Trigger an emergency alert directly from the home screen.
- **Live Location:** Retrieve the phone's GPS location and include a Google Maps link in emergency messages.
- **Emergency Contacts:** Register and manage up to three trusted emergency contacts.
- **SMS Alerts:** Send emergency messages directly to registered contacts using the device's SIM.
- **Emergency Call:** Quick access to India's emergency number 112 through the phone dialler.
- **Nearby Police Stations:** Open a nearby police station search in Google Maps.
- **Alert Records:** Store emergency alert records locally using Room Database.
- **Clean Interface:** A simple, accessible interface built with Jetpack Compose.

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Kotlin | Primary programming language |
| Jetpack Compose | Modern Android UI |
| Material 3 | UI components and styling |
| Room Database | Local data persistence |
| Google Play Services Location | GPS location retrieval |
| Android SMS Manager | Emergency SMS transmission |
| Android ViewModel | UI state management |
| Kotlin Coroutines & Flow | Asynchronous operations |
| KSP | Room code generation |

## 📱 Requirements

- Android 8.0 (API 26) or higher.
- A compatible Android device.
- A working SIM card with outgoing SMS service for SMS alerts.
- Location services enabled for GPS-based location sharing.
- Required Android permissions granted.

## 🚀 Getting Started

### Option 1: Download the APK

1. Open the repository's **Releases** section.
2. Download the latest SHE-ILD APK.
3. Transfer it to your Android device if necessary.
4. Allow installation from the relevant source when Android requests it.
5. Install and launch SHE-ILD.

### Option 2: Clone the Repository

Clone the project:

```bash
git clone https://github.com/habihussain24-cloud/she-ild.git
```

Open the project in Android Studio.

Allow Gradle to synchronize dependencies, then connect an Android device or start an emulator.

Build and run the application using Android Studio.

## 🔐 Permissions

SHE-ILD requests permissions for:

- **Fine Location:** Retrieve accurate GPS coordinates.
- **Coarse Location:** Allow approximate location access.
- **Send SMS:** Send emergency messages to registered contacts.

Permissions are requested through Android's permission system.

## 🚨 How SOS Works

1. The user activates the SOS button.
2. The application retrieves the device's current location.
3. An emergency message is prepared with a Google Maps location link when coordinates are available.
4. The message is sent to registered emergency contacts using Android's SMS service.
5. The alert attempt and its status are stored locally.

**Important:** SMS transmission depends on the SIM operator's outgoing SMS service, network availability, and applicable plan conditions. Successful submission by Android does not guarantee delivery.

## ⚠️ Important Safety Information

- SHE-ILD is a personal safety prototype and is not a replacement for official emergency services.
- The police alert feature in this version is a demonstration interface. It does not transmit an alert to police stations.
- The 112 button opens the phone dialler. The user must initiate the call.
- SMS alerts require an available outgoing SMS service.
- GPS accuracy and availability depend on the device and its environment.
- Users should verify that their emergency contacts and phone numbers are correct.

For immediate emergency assistance in India, users can contact **112**.

## 🗂️ Project Information

- **Project:** SHE-ILD
- **Platform:** Android
- **Package Name:** `com.sheild.safety`
- **Minimum Android Version:** Android 8.0 (API 26)
- **Version:** 1.0

## 📄 License

This project is currently provided for demonstration and evaluation purposes. Please contact the repository owner for permission before redistribution or commercial use.

---

**SHE-ILD — Because safety should never be an afterthought.** 🛡️
