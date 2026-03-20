# Firebase Modules for VocaWordClassifier

These are the specific Firebase modules currently defined (but temporarily commented out) in your `app/build.gradle.kts`. These will be essential for your "Word Classifier" app once you enable the Google Services plugin.

### **1. Firebase BOM (Bill of Materials)**
*   **Dependency:** `platform("com.google.firebase:firebase-bom:32.7.1")`
*   **Purpose:** This is a "master" library that ensures all other Firebase libraries are compatible with each other. You don't have to specify version numbers for individual Firebase modules when using this.

### **2. Cloud Firestore**
*   **Dependency:** `implementation("com.google.firebase:firebase-firestore-ktx")`
*   **Use in Project:** 
    *   Storing word definitions and examples.
    *   Saving user progress (which words are mastered, triaged, or need review).
    *   Storing user profiles.

### **3. Firebase Authentication**
*   **Dependency:** `implementation("com.google.firebase:firebase-auth-ktx")`
*   **Use in Project:**
    *   Securely logging users in via Email/Password.
    *   Social logins (Google, etc.) so users don't have to create a new account.
    *   Linking user progress data to a specific unique User ID (UID).

### **4. Cloud Storage**
*   **Dependency:** `implementation("com.google.firebase:firebase-storage-ktx")`
*   **Use in Project:**
    *   Storing images for words (e.g., visual flashcards).
    *   Storing audio pronunciation files for words.
    *   User-uploaded content (if any).

---

### **Status Note**
These modules are currently **commented out** in your code because the `google-services.json` file is missing. 
**To enable them:** 
1. Add your `google-services.json` to the `/app` folder.
2. Uncomment these dependencies in `app/build.gradle.kts`.
3. Uncomment `id("com.google.gms.google-services")` in your root and app-level build files.
