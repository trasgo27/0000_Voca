# Fix: JDK Version Discrepancy in Android Studio

If your System PowerShell shows **Java 21** but the Android Studio Terminal shows **Java 20**, follow these steps to synchronize them.

### **Why this happens**
Android Studio caches your environment variables (like `PATH` and `JAVA_HOME`) when it first starts. Even if you update your Windows settings, the terminal inside Android Studio won't see the changes until the IDE process is fully refreshed.

---

### **Step 1: The "Clean Restart" (Recommended)**
Android Studio often needs a force-refresh to pick up new system variables.
1.  Go to **File > Invalidate Caches...**
2.  Select **"Just Restart"**.
3.  Once it reopens, open a **new** terminal tab (Alt+F12) and type `java -version`.

---

### **Step 2: Check for Terminal Settings Overrides**
Android Studio might be manually overriding your terminal environment.
1.  Go to **File > Settings** (or `Ctrl+Alt+S`).
2.  Navigate to **Tools > Terminal**.
3.  Look at the **Environment variables** field. 
    *   If it is NOT empty, check if `JAVA_HOME` or `PATH` is hardcoded to version 20. If so, delete those entries.
4.  Ensure **"Shell integration"** is checked.

---

### **Step 3: Verify System vs User Variables**
Windows has two sets of environment variables. Sometimes the system terminal sees one, and Android Studio sees the other.
1.  Search for **"Edit the system environment variables"** in your Start menu.
2.  Click **Environment Variables**.
3.  Look at both the **User variables** (top) and **System variables** (bottom).
4.  Ensure the **JDK 21** path is in the **System variables** Path and is moved to the **top** of the list.

---

### **Step 4: Temporary PowerShell Workaround**
If you don't want to restart and just want to run the emulators now, you can force the version 21 path directly in your Android Studio terminal tab:

```powershell
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-21.0.6.7-hotspot"  # Update with your actual path
$env:Path = "$env:JAVA_HOME\bin;" + $env:Path
java -version
```

Once `java -version` returns **21**, your `firebase emulators:start` command will work.
