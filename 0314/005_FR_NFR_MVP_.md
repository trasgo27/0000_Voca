# Functional, Non-Functional Requirements & MVP

This document outlines the core requirements for the Word Classification Mobile App and defines the scope of the Minimum Viable Product (MVP).

## 1. Functional Requirements (FR)
What the system *must do*.

| ID | Feature | Description |
| :--- | :--- | :--- |
| FR-01 | User Authentication | System must allow login via Phone Number and username registration. |
| FR-02 | CSV Import | System must support bulk importing English words via CSV files. |
| FR-03 | CSV Validation | System must check for CSV schema correctness before processing. |
| FR-04 | Word Enrichment | System must fetch translations (ES, FR, AR), phonetic pronunciation, audio, and context phrases via an external API. |
| FR-05 | 4-Tier Classification | System must allow manual classification of words into: ❌ (Difficult), ❔ (Learning), ✅ (Mastered), 🔲 (Unclassified). |
| FR-06 | Sequential Triage | System must present imported words one at a time for initial classification. |
| FR-07 | Targeted Review | System must allow reviewing words filtered by a specific difficulty level. |
| FR-08 | Word Search | System must allow searching for specific English words in the user's database. |
| FR-09 | Visual Stats | System must display the total count of words per classification group. |
| FR-10 | Review Counter | System must track and display the number of times a word has been reviewed. |

## 2. Non-Functional Requirements (NFR)
How the system *must be*.

| ID | Category | Description |
| :--- | :--- | :--- |
| NFR-01 | Performance | Audio playback and screen transitions must be near-instant (low latency). |
| NFR-02 | Scalability | Infrastructure must handle a growing personal dictionary (thousands of words). |
| NFR-03 | Usability | User Interface must prioritize speed ("minimal touches" philosophy). |
| NFR-04 | Availability | Remote data (Cloud DB/Storage) must be accessible 24/7. |
| NFR-05 | Reliability | Data must persist reliably in the Google Cloud Database upon every update. |
| NFR-06 | Security | User data should be isolated and protected within the Cloud DB environment. |
| NFR-07 | Interoperability | System must integrate smoothly with External APIs and Google Cloud SDKs. |

## 3. MVP Scope (Minimum Viable Product)
The initial release will focus on the most critical paths.

*   **Platform**: Android-only (Mobile).
*   **Infrastructure**: Cloud-only storage (Room/Offline logic is post-MVP).
*   **Core Flow**: CSV Import → API Enrichment → 4-Tier Classification → Review Mode.
*   **Essential Data**: English word, single Spanish translation, phonetic info, and audio.
*   **UI**: Basic functional MVVM architecture with stats display.
