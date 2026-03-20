# Project Summary: VocaWordClassifier

### 1. Project Identity & Structure
*   **Project Name:** VocaWordClassifier
*   **Root Folder:** D:/00_Repos/0000_Voca/MVP
*   **Module Structure:** Single-module project (:app).
*   **Language:** Kotlin with Gradle Kotlin DSL (.kts files).
*   **Architecture Pattern:** MVP (Model-View-Presenter).

### 2. Build Configuration
*   **Android Gradle Plugin (AGP):** Version 8.13.2.
*   **Kotlin Version:** 1.9.22.
*   **Top-level Plugins:** 
    *   com.android.application
    *   org.jetbrains.kotlin.android
    *   com.google.gms.google-services (active).
*   **Recent Changes:** 
    *   Commented out unused `buildscript` block in root `build.gradle.kts`.
    *   Configured Firebase Emulators in `MainActivity.kt`.
    *   Enabled `usesCleartextTraffic` in `AndroidManifest.xml` for local testing.

### 3. UI & Navigation
*   **UI Components:** Uses Fragments (e.g., MenuFragment.kt).
*   **Layouts:** XML-based layouts (e.g., fragment_menu.xml).
*   **Navigation:** Uses the Jetpack Navigation component (nav_graph.xml).

### 4. Firebase Integration (Spark Plan)
The app is integrated with Google Firebase services under the Spark (Free) Plan.
*   **Services Used:** Authentication, Firestore, Cloud Storage.
*   **Key Spark Plan Limits:**
    *   Firestore: 50k reads / 20k writes per day.
    *   Cloud Storage: 5GB total / 1GB download per day.

### 5. Local Development Requirements
*   **JDK 21+:** Required to run **Firebase Emulator Suite** (via Firebase CLI).
*   **JDK 17:** Used for Android app compilation (Gradle).
*   **Firebase CLI:** `firebase-tools` must be installed via npm.

### 6. Current Technical State
*   **Sync Status:** Successful.
*   **Emulators:** Configured for Auth (9099), Firestore (8080), and Storage (9199).
