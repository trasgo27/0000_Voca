# Troubleshooting: Java Version Mismatch (Major Version 64)

The error you are seeing (`Unsupported class file major version 64`) is a standard Java compatibility issue. It is **not** caused by having Android Studio on C: and the project on D:.

### The Cause
*   **Major Version 64** = Java 20.
*   **Gradle 7.4.2** (seen in your logs) only supports up to Java 17.
*   **Android Gradle Plugin (AGP) 8.2.0** (which we used in our config) **requires** Gradle 8.2 or higher.

The system is trying to run the build using Java 20 with an old version of Gradle, and they are not speaking the same "language."

### The Solution

#### Step 1: Force Gradle 8.2.1 via Wrapper
Since I cannot write binary `.jar` files safely, please run this command in your terminal inside the `d:\00_Repos\0000_Voca\MVP` folder:

```powershell
gradle wrapper --gradle-version 8.2.1
```
*(If you don't have `gradle` installed in your global CMD, skip to the Android Studio steps below).*

#### Step 2: Configure Android Studio JDK
1.  Open your project in **Android Studio**.
2.  Go to **File** > **Settings** (or `Ctrl+Alt+S`).
3.  Navigate to **Build, Execution, Deployment** > **Build Tools** > **Gradle**.
4.  Look for **Gradle JDK**.
5.  **Change it to JDK 17** (usually listed as "jbr-17" or "Embedded JDK"). 
    *   *Do NOT use JDK 20 or higher for now, as it requires experimental Gradle features.*

#### Step 3: Sync Project
1.  Click the **"Elephant" icon** (Sync Project with Gradle Files) in the top right.
2.  The error should disappear as Android Studio will now use a compatible version.

### Summary of Versions
| Component | Required Version |
| :--- | :--- |
| **Java (JDK)** | 17 (Bundled with Android Studio) |
| **Gradle** | 8.2.1 |
| **Android Plugin** | 8.2.0 |
