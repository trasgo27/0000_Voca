# Milestone 1.1: Project Initialization - Detailed Steps

This document breaks down **Milestone 1.1** into granular, actionable tasks for the development team.

## Overview
**Goal**: Establish a clean, scalable Android Studio project using Kotlin and the MVVM architecture.

---

## Technical Tasks

### 1. Project Creation
- [ ] **Open Android Studio**: Select "New Project".
- [ ] **Template**: Choose "Empty Activity".
- [ ] **Configuration**:
    - **Name**: `VocaWordClassifier` (or preferred name).
    - **Package Name**: `com.voca.wordclassifier`.
    - **Language**: Kotlin.
    - **Minimum SDK**: API 29 (Android 10.0).
    - **Build Configuration Language**: Kotlin DSL (`build.gradle.kts`).

### 2. Gradle & Dependency Setup
- [ ] **Update `libs.versions.toml`**: (If using Version Catalog) or `build.gradle.kts` to include:
    - AndroidX Core & Lifecycle.
    - Navigation Component (Fragment & UI).
    - Coroutines (Core & Android).
    - ViewModel & LiveData.
- [ ] **Sync Project**: Ensure all dependencies are correctly resolved.

### 3. MVVM Package Structure
Create the following directory structure inside `com.voca.wordclassifier`:
- [ ] `data/`:
    - `model/`: Data classes (e.g., `WordItem`).
    - `repository/`: Repository classes for DB/API interaction.
    - `remote/`: API interfaces and network clients.
- [ ] `ui/`:
    - `view/`: Fragments/Activities (e.g., `MainActivity`, `MenuFragment`).
    - `viewmodel/`: ViewModels (e.g., `MainViewModel`).
    - `adapter/`: RecyclerView adapters for word lists.
- [ ] `di/`: (Optional but recommended) Dependency Injection setup (Hilt/Koin).
- [ ] `util/`: Helper classes and extensions.

### 4. Base Components
- [ ] Create `BaseFragment` or `BaseViewModel` if shared logic is anticipated.
- [ ] Configure `MainActivity` as the single activity container with a `NavHostFragment`.

---

## Success Criteria
- [ ] The project builds and runs on an Android 10+ emulator or device.
- [ ] The folder structure is clearly visible and follows the MVVM pattern.
- [ ] Navigation is initialized (Blank Menu screen is reachable).
