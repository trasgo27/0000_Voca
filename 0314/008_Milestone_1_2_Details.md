# Milestone 1.2: Dependency Configuration - Detailed Steps

This document outlines the libraries and configurations implemented in the project's build system during **Milestone 1.2**.

## Overview
**Goal**: Integrate the necessary toolset for networking, background processing, navigation, and cloud connectivity.

---

## 1. Gradle Infrastructure
I have initialized the root-level Gradle scripts to define the project structure:
- **`settings.gradle.kts`**: Defines the project name and includes the `:app` module.
- **`gradle.properties`**: Configures AndroidX and memory settings.
- **`build.gradle.kts` (Root)**: Manages top-level plugin versions.

## 2. Implemented Dependencies

### Core UI & Navigation
- **Navigation Component**: Used for managing Fragment transactions and deep linking.
- **ViewBinding**: Enabled to reduce boilerplate code and ensure type-safe view access.

### Background Processing
- **Kotlin Coroutines**: The standard for asynchronous programming in Android, used for API calls and DB operations without blocking the main thread.

### Cloud Services (Google Cloud)
To meet the "Google Cloud Database" and "Google Cloud Storage" requirements, I have integrated the **Firebase SDK** (the native Android gateway to Google Cloud):
- **Cloud Firestore**: A NoSQL document database for word storage and real-time sync.
- **Cloud Storage**: Used for hosting and fetching `.mp3` pronunciation files.
- **Firebase Auth**: Prepared for future-proof identity management (e.g., login via phone number).

---

## 3. Configuration Breakdown
The `app/build.gradle.kts` file has been configured with:
*   **Compile/Target SDK**: 34
*   **Min SDK**: 29 (Android 10+)
*   **Java Version**: 1.8 compatibility.

## 4. Next Steps
The project is now "compilable" in terms of logic. We can proceed to **Milestone 1.3: Core UI Skeleton**, where we will create the actual screen layouts.
