# Grama Suvidha

> A clean, modern Android app for viewing village development projects, budgets, locations, and progress details.

## 🚀 Overview

**Grama Suvidha** is an Android application built with Kotlin that showcases project details for village infrastructure and community development. It uses local JSON asset data, Room database persistence, and an intuitive UI layout to make project exploration simple and user-friendly.

## ✨ Key Features

- Splash screen entry experience
- Login screen for access flow
- Dashboard with quick stats and actions
- Project list with rich summary cards
- Detailed project view with budget, location, timeline, and status
- Local storage using Room and JSON asset data
- Support for Hindi-style regional string resources (Kannada)

## 🧱 Tech Stack

- Kotlin
- Android SDK 34
- AndroidX AppCompat, Core KTX, ConstraintLayout
- Material Design components
- RecyclerView and CardView
- ViewModel + LiveData
- Room database with KSP compiler
- Coroutines
- Gson
- Coil image loader
- Navigation component

## 📁 Project Structure

- `app/src/main/java/com/gramasuvidha/` - app source code
- `app/src/main/res/` - layouts, drawables, strings, themes
- `app/src/main/assets/projects.json` - sample project data
- `app/src/main/AndroidManifest.xml` - app permissions and activities

## 🔧 Setup

1. Clone the repository:
   ```bash
   git clone https://github.com/SharathKumarAL/grama-suvidha.git
   cd grama-suvidha
   ```
2. Open the project in Android Studio.
3. Let Gradle sync and install required SDKs.
4. Run the app on an emulator or physical device.

## 📌 Build Config

- `minSdkVersion`: 24
- `targetSdkVersion`: 34
- `compileSdkVersion`: 34
- Kotlin JVM target: 17

## ✅ Notes

- Internet permission is included for future network support.
- The project is currently configured to use local JSON data and Room persistence.
- `viewBinding` is enabled for easier UI handling.

## 📫 Contact

For questions or improvements, feel free to open an issue on GitHub.
