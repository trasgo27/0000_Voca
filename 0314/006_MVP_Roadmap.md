# MVP Roadmap: Word Classification Mobile App

This roadmap outlines the path to a Minimum Viable Product (MVP), organized into 6 phases and 18 specific milestones.

---

## Phase 1: Development Environment & Foundation
**Goal**: Set up the core workspace and architectural skeleton.

*   **Milestone 1.1: Project Initialization**
    *   Setup Android Studio project with Kotlin & Gradle.
    *   Define package structure (MVVM: Model, View, ViewModel).
*   **Milestone 1.2: Dependency Configuration**
    *   Integrate Google Cloud SDKs.
    *   Setup Coroutines and Navigation Component.
*   **Milestone 1.3: Core UI Skeleton**
    *   Create base Layouts for Menu, Triage, and Review screens (placeholders).

---

## Phase 2: Cloud Infrastructure & Authentication
**Goal**: Establish the remote source of truth and user identity.

*   **Milestone 2.1: Google Cloud Database Setup**
    *   Design and deploy the initial schema (10-column word table).
*   **Milestone 2.2: Auth Logic Implementation**
    *   Build the Phone Number login and Username registration flow.
*   **Milestone 2.3: Cloud Storage Connectivity**
    *   Verify connectivity to Google Cloud Storage for audio fetching.

---

## Phase 3: Bulk Word Management (Ingestion)
**Goal**: Enable mass entry of data into the system.

*   **Milestone 3.1: CSV Parser Implementation**
    *   Build logic to read and validate user-provided CSV files.
*   **Milestone 3.2: API Integration (Enrichment)**
    *   Connect to the Word Processing API to fetch translations, context, and phonetics.
*   **Milestone 3.3: Sync Engine**
    *   Build the service that uploads enriched CSV data to the Cloud DB.

---

## Phase 4: The Triage & Classification Engine
**Goal**: Implement the core "Initial Triage" loop.

*   **Milestone 4.1: Word Presentation logic**
    *   Develop the UI to display word data one by one from the "Unclassified" pool.
*   **Milestone 4.2: Classification UI**
    *   Implement the ❌, ❔, ✅, 🔲 button logic.
*   **Milestone 4.3: Real-time DB Updates**
    *   Ensure classification changes are instantly persisted to the Cloud DB.

---

## Phase 5: Learning & Review Modes
**Goal**: Provide functional study tools.

*   **Milestone 5.1: Filtered Query Engine**
    *   Develop the logic to pull words based on specific classification levels.
*   **Milestone 5.2: Audio & Media Integration**
    *   Implement audio playback and phonetic display within the presentation screen.
*   **Milestone 5.3: Review Counter System**
    *   Enable incrementing the "Review Counter" each time a word is studied.

---

## Phase 6: Polish, Stats & MVP Delivery
**Goal**: Ensure the app is stable and provides visual feedback.

*   **Milestone 6.1: Progress Indicators**
    *   Implement the visual total count for each classification group on the Main Menu.
*   **Milestone 6.2: Final Stability Pass**
    *   Error handling for API failures and offline scenarios (MVP graceful degradation).
*   **Milestone 6.3: MVP Validation**
    *   End-to-end testing of the CSV -> Triage -> Review cycle.

---
**Current Status**: Planning & Documentation Complete. Ready for Phase 1.
