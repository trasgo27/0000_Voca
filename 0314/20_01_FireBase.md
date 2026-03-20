# Firebase Setup Guide for Voca Word Classifier

Follow these steps to connect your project to Google Cloud services (Phase 2 of the Roadmap).

---

### Step 1: Create the Project
1.  **Access the Console**: Open your browser and navigate to the [Firebase Console](https://console.firebase.google.com/).
2.  **Login**: Sign in with your Google Account if you haven't already.
3.  **Initiate Project**: Click on the large **"Add project"** tile (or "Create a project").
4.  **Name the Project**:
    - In the "Project name" field, type `VocaWordClassifier`.
    - Agree to the Firebase terms.
    - Click **"Continue"**.
5.  **Google Analytics Configuration**:
    - You will see a toggle for "Enable Google Analytics for this project".
    - **Recommendation**: Turn this **OFF** for the MVP to skip the configuration screens.
    - Click **"Create project"** (or "Continue" if you left it on).
6.  **Initialization**:
    - Wait for the circular progress bar to finish (usually takes ~30 seconds).
    - Once the "Your new project is ready" message appears, click **"Continue"**.

### Step 2: Register the Android App
1.  On the Project Overview page, click the **Android icon**.
2.  **Android package name**: Enter `com.voca.wordclassifier` (Important: Must match exactly).
3.  **App nickname**: `Voca MVP`.
4.  Click **"Register app"**.

### Step 3: Add the Configuration File
1.  Download the **`google-services.json`** file.
2.  Place this file in your project directory at:
    `d:\00_Repos\0000_Voca\MVP\app\`
3.  In Firebase Console, click "Next" until you finish the wizard (I have already configured the code-side dependencies for you).

### Step 4: Enable Required Services
In the Firebase Console left-hand menu, enable:
-   **Authentication**: Click "Get Started" and enable the **Anonymous** or **Phone** sign-in provider (as per Milestone 2.2).
-   **Firestore Database**: Click "Create database", choose a location near you, and start in **"Test mode"** (allows us to read/write for development).
-   **Storage**: Click "Get Started" and "Done" (Required for Milestone 3.2: MP3 assets).

---

### Verification
Once the `google-services.json` is in the `app/` folder, go back to **Android Studio** and:
1.  Click the **"Elephant" (Sync)** icon.
2.  Uncomment the Firebase lines in `build.gradle.kts` (or ask me to do it for you once the file is in place).
