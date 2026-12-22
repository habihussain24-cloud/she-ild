
package com.sheild.safety.data.sms

class AlertMessageBuilder {

    fun buildMessage(
        latitude: Double?,
        longitude: Double?
    ): String {

        val locationMessage = if (
            latitude != null && longitude != null
        ) {
            "My current location:\n" +
                    "https://www.google.com/maps?q=$latitude,$longitude"
        } else {
            "My current location is unavailable."
        }

        return """
            EMERGENCY ALERT - SHE-ILD

            I may be in danger and need assistance.
            Please try to contact me immediately.

            $locationMessage

            This is an automated safety alert.
        """.trimIndent()
    }
}
