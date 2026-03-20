# WORD CLASSIFICATION MOBILE APP - TECHNICAL DOCUMENTATION

## 1. Core Purpose
The application centralizes English word learning to reduce friction caused by fragmented information (notes, dictionaries, etc.). It provides a single platform to import, generate context, pronounce, and classify "palabras inglesas EngWords".

## 2. Software Overview
* **Platform:** Mobile (Android 10+)
* **User System:** Single user (no complex roles).
* **Focus:** Word classification and practice.
* **Backend:** **Google Cloud Database**.
* **Processing:** **API to process "palabras inglesas EngWords"**.

## 3. Functional Requirements

### 3.1. Word Management and Classification
* **Word Registration:** Import new lists of "palabras inglesas EngWords" via **CSV files**.
* **Difficulty Classification:** 
  1. ❌ (Red Cross) - Difficult / Unknown
  2. ❔ (Yellow Question) - Learning / Doubts
  3. ✅ (Green Check) - Mastered / Known
* **Search and Query:** Search for "palabras inglesas EngWords" in the personal database. Filter by difficulty levels.

### 3.2. Learning and Practice Process
* **Initial Classification Mode:** When a new CSV is imported, the user sees each word with the three buttons (❌ ❔ ✅) to assign an initial level.
* **Review Mode:** 
  - **Mode 1:** Review general words from the database.
  - **Mode 2:** Review words specifically belonging to a selected difficulty level.

### 3.3. User Interface (UI/UX)
* **Visual Progress:** Displays the total count of "palabras inglesas EngWords" within each classification group.

## 4. Technical Architecture

### 4.1. Pattern and Stack
* **Architecture:** MVVM (Model-View-ViewModel).
* **Languages & Tools:** Kotlin, Android Studio.
* **Data Layer:** 
  - Local: Room (SQLite) for offline functionality.
  - Remote: **Google Cloud Database**.
  - Logic: **API for processing words**.

### 4.2. Generated Data Structure
When a CSV is uploaded, the system generates a table with 10 columns:
1. English Word
2. Spanish Translation
3. French Translation
4. Arabic Translation
5. Context Phrase 1 (English)
6. Context Phrase 2 (English)
7. Context Phrase 3 (English)
9. Phonetic Pronunciation
10. Audio Pronunciation

## 5. Discrepancies and Points for Review

> [!WARNING]
> The following points require clarification or final decision:
> 1. **Data Model Relationship:** It is not yet clear if the relationship between Words and Difficulty should be Many-to-Many or One-to-Many (specifically regarding words that can function as multiple parts of speech, e.g., "can" as a verb vs. a noun).
> 2. **UI Interactivity:** The exact threshold for "minimal touches" in the user interface is pending final specification.

---