# Troubleshooting Build Error: Missing Google Services

The error you are likely seeing in Android Studio is related to the **Google Services Plugin** I added in the previous step.

### The Issue
I added `id("com.google.gms.google-services")` to your `build.gradle.kts`. This plugin requires a file named `google-services.json` to be placed in the `app/` folder. This file contains your specific Google Cloud/Firebase project credentials.

### How to Fix It (2 Options)

#### Option A: Disable Firebase for now (Recommended to see the UI)
If you just want to see the UI fragments we built, we can comment out the Firebase plugins. I have applied this change to your files so you can run the app immediately.

#### Option B: Add your `google-services.json`
If you already have a Firebase project:
1.  Go to the [Firebase Console](https://console.firebase.google.com/).
2.  Download the `google-services.json` file for your Android app.
3.  Paste it into: `d:\00_Repos\0000_Voca\MVP\app\`

---

### Additional Fix: Gradle Wrapper
I noticed the "Gradle Elephant" might be spinning because the project is missing the `gradlew` executable. 

Please run this command in your terminal inside the `MVP` folder to generate the wrapper:
```powershell
gradle wrapper
```

I have temporarily disabled the Firebase plugin in your Gradle files so you can sync and run the UI skeleton.
