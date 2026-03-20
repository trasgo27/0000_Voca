# Milestone 1.3: Core UI Skeleton - Detailed Steps

This document details the UI foundation created during **Milestone 1.3**.

## Overview
**Goal**: Create the navigation structure and placeholder screens for the core application flow.

---

## 1. Navigation Architecture
I have implemented a **Single Activity Architecture** using the Android Jetpack Navigation Component.
- **`nav_graph.xml`**: Defines the destinations (`MenuFragment`, `TriageFragment`, `ReviewFragment`) and the transition actions between them.
- **`MainActivity`**: Acts as the host container for the `NavHostFragment`.

## 2. Screen Layouts
The following placeholder layouts were created with functional components:
- **`fragment_menu.xml`**: Contains primary action buttons (Input, 1st Time, Review, Logout).
- **`fragment_triage.xml`**: Includes the word display area and the four-tier classification buttons (❌, ❔, ✅, 🔲).
- **`fragment_review.xml`**: Basic container for practice logic.

## 3. Implementation Details
*   **ViewBinding**: Fully integrated into all Fragments and the Activity to ensure safe view access.
*   **Kotlin Fragments**: Created with `onViewCreated` logic to handle basic navigation.
*   **Manifest Configuration**: `MainActivity` is registered as the LAUNCHER activity.

## 4. Next Steps
With the UI skeleton in place, Phase 1 is officially complete. We can now move to **Phase 2: Cloud Infrastructure & Authentication**, starting with the **Google Cloud Database Setup (Milestone 2.1)**.
