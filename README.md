# Little Lemon

Little Lemon is a native Android restaurant app developed for the Meta Android Developer Capstone. It provides a persistent onboarding flow, a remotely sourced food menu, local data storage, menu search and category filters, and a user profile.

## Features

- Registers a user with first name, last name, and email validation.
- Remembers the registration state and opens the correct screen on subsequent launches.
- Downloads the Little Lemon menu from the Meta course API.
- Stores menu items locally with Room and observes updates through LiveData.
- Searches menu items by title in real time.
- Filters the menu using categories generated from the downloaded data.
- Displays remote menu images with local fallbacks for unavailable assets.
- Shows the saved user information and supports logging out.

## Screens

| Onboarding | Home | Profile |
|:---:|:---:|:---:|
| <img src="docs/onboarding-screen.png" alt="Onboarding screen" width="240"> | <img src="docs/home-screen.png" alt="Home screen" width="240"> | <img src="docs/profile-screen.png" alt="Profile screen" width="240"> |

## App Flow

The app checks `SharedPreferences` when it starts. New users are sent to Onboarding, while registered users go directly to Home. Selecting the profile image opens Profile, and logging out clears the stored user data before returning to Onboarding.

```text
Onboarding -> Home -> Profile
     ^                   |
     +------ Log out ----+
```

## Architecture and Data

- **UI:** Jetpack Compose and Material 3.
- **Navigation:** Navigation Compose with Onboarding, Home, and Profile destinations.
- **User data:** `SharedPreferences` stores registration state and profile details.
- **Networking:** Ktor retrieves and deserializes the JSON menu with Kotlin Serialization.
- **Local storage:** Room persists menu items so previously downloaded content remains available locally.
- **Images:** Glide loads menu images, with bundled drawables used when source images are unavailable.

At launch, `MainActivity` refreshes the menu from the remote endpoint on an IO coroutine and inserts the result into Room. Home observes the database and applies the selected search phrase and category before rendering the list.

Menu endpoint:

```text
https://raw.githubusercontent.com/Meta-Mobile-Developer-PC/Working-With-Data-API/main/menu.json
```

## Tech Stack

- Kotlin
- Jetpack Compose
- Material 3
- Navigation Compose
- Room with KSP
- Ktor
- Kotlin Serialization
- Glide Compose
- Coroutines and LiveData

## Wireframe

The initial Home screen layout was planned with the following wireframe:

<img src="docs/wireframe.jpg" alt="Little Lemon Home screen wireframe" width="420">

## Run the Project

1. Clone the repository:

   ```bash
   git clone https://github.com/Morphy137/LittleLemon-App.git
   ```

2. Open the project in Android Studio.
3. Allow Gradle to sync and install any requested Android SDK components.
4. Run the `app` configuration on an emulator or Android device running API 23 or later.

The menu refresh requires an internet connection. No API key or additional configuration is needed.
