# Technical Specifications
**Project:** Word Classification Mobile App

---

## 1. Introduction

### 1.1 Purpose
The central purpose of this application is to centralize English word learning, reducing the friction caused by fragmented information across various notes and dictionaries. It offers a unified platform to import, generate context and pronunciation, and classify English words ("palabras inglesas EngWords").

### 1.2 Target Audience
Single user focused on word classification and practice, without complex role management systems.

## 2. System Overview

### 2.1 Supported Platforms
Mobile (Android 10+)

### 2.2 Core Infrastructure
* **Backend:** Google Cloud Database.
* **Object Storage:** Google Cloud Storage for mp3 files.
* **Processing:** External API specialized in processing "palabras inglesas EngWords".

## 3. Functional Requirements

### 3.1 Word Management
1. **Importing:** Support for bulk import of new lists via CSV files.
2. **Classification:**
   - ❌ (Red Cross): Difficult / Unknown
   - ❔ (Yellow Question): Learning / Doubts
   - ✅ (Green Check): Mastered / Known
   - 🔲 (White Square): Not Assigned / Not Classified by the user yet.
3. **Search & Filter:** Users must be able to search the personal database and filter by difficulty levels.

### 3.2 Learning Mechanics
1. **Initial Triaging Mode:** Upon CSV import, each word must be presented sequentially for initial difficulty assignment (❌ ❔ ✅ 🔲).
2. **Review Modes:**
   - *Mode 1 (General Review):* Iterating through words across the entire database.
   - *Mode 2 (Targeted Review):* Iterating exclusively through words of a specific difficulty level.

### 3.3 User Interface (UI/UX)
* Provide visual progress indicators displaying the total count of words in each difficulty group.
* Maintain minimalistic interactions (exact "minimal touches" thresholds to be determined).

## 4. Technical Architecture

### 4.1 Software Pattern
Model-View-ViewModel (MVVM).

### 4.2 Tech Stack
* **Development Environment:** Android Studio
* **Primary Language:** Kotlin
* **No Local Storage:** In the future Room (SQLite) for offline capabilities.
* **Remote Storage:** Google Cloud Database
* **Business Logic / APIs:** Custom API for fetching translations, context, and audio.

## 5. Data Model Structure

Upon processing a CSV upload, the system must generate and persist a table comprising the following 10 columns:
1. English Word
2. Spanish Translation
3. French Translation
4. Arabic Translation
5. Context Phrase 1 (English)
6. Context Phrase 2 (English)
7. Context Phrase 3 (English)
8. Review Counter
9. Phonetic Pronunciation
10. Audio Pronunciation

## 6. Discrepancies and Points for Review

> [!IMPORTANT]
> **Data Model Relationship**: The relationship between Words and Difficulty is One-to-Many.

> [!WARNING]
> **UI Interactivity**: The exact threshold for "minimal touches" in the user interface is pending final specification.
