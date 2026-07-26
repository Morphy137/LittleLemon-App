package com.example.littlelemon

import android.content.SharedPreferences

interface Destinations {
    val route: String
}

object OnboardingDestination : Destinations {
    override val route = "Onboarding"
}

object HomeDestination : Destinations {
    override val route = "Home"
}

object ProfileDestination : Destinations {
    override val route = "Profile"
}

object UserPreferences {
    const val FILE_NAME = "little_lemon_user"
    const val FIRST_NAME = "first_name"
    const val LAST_NAME = "last_name"
    const val EMAIL = "email"

    fun isRegistered(preferences: SharedPreferences): Boolean =
        preferences.contains(FIRST_NAME) &&
            preferences.contains(LAST_NAME) &&
            preferences.contains(EMAIL)
}
