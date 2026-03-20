# Project Overview: Word Classification Mobile App

This document provides a high-level summary of the infrastructure, architecture, and software requirements for the Word Classification Mobile App.

## 1. Infrastructure Overview
The application follows a **Cloud-First** infrastructure model to ensure data persistence and high availability for the user.

*   **Database (Remote Storage)**: Powered by **Google Cloud Database**. It serves as the primary source of truth for word data, user progress, and classification levels.
*   **Object Storage**: Uses **Google Cloud Storage** to host and serve `.mp3` audio files for word pronunciations.
*   **External API Interface**: A custom processing engine that handles the transformation of raw English words into enriched data (translations, phonetic transcriptions, context sentences, and audio generation).
*   **Connectivity**: Designed for real-time synchronization with cloud services, with offline capabilities planned as a future iteration.

## 2. Technical Architecture
The system employs modern mobile development patterns to separate concerns and ensure maintainability.

*   **Design Pattern**: **MVVM (Model-View-ViewModel)**.
    *   **Model**: Represents the data structures (the 10-column word table) and interface with the Cloud DB/API.
    *   **ViewModel**: Manages UI-related data and communication between the Model and the View.
    *   **View (UI)**: Minimalist Kotlin/Android-based interface focused on "minimal touches" for speed.
*   **Data Flow**:
    1.  **Ingestion**: CSV is uploaded and checked.
    2.  **Enrichment**: External API processes words and generates metadata.
    3.  **Persistence**: Data is synced to Google Cloud DB and Storage.
    4.  **Presentation**: Words are pulled from the DB and presented to the user for classification or review.

## 3. Software Requirements

### 3.1 Functional Requirements
*   **Word Registration**: Bulk import functionality via CSV.
*   **Classification System**: A four-tier triage system using specialized icons:
    *   ❌ (Difficult), ❔ (Learning), ✅ (Mastered), 🔲 (Unclassified).
*   **Learning Modes**:
    *   **Triage**: Rapid sequential classification for new entries.
    *   **Review**: Targeted practice based on specific difficulty levels or general database sweeps.
*   **Progress Tracking**: Integrated counters and visual indicators within the UI to show mastery progress.

### 3.2 Tech Stack
*   **Language**: Kotlin (for Android Native development).
*   **IDE**: Android Studio.
*   **OS Target**: Android 10 (API Level 29) and above.
*   **Backend Integration**: Google Cloud SDK for database and storage management.

---
*For a detailed breakdown of specific data columns and flow details, refer to `001_Technical_Specifications.md` and `002_Flowcharts.md`.*
