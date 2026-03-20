Software Requirement Specifications (SRS) for a MVP

Project: VocabBuilder Android - v2.0

1. General Description

This  document  defines  the  requirements  for  a  native  Android  application  designed  for  Minimum Valuable Product MVP of the English  words classification Mobile App. 

The system is built to process large data volumes (up to 10,000 words) by user efficiently and works entirely

online.

2. System Scope

- Bulk import of English word lists via CSV.

- Automated generation of translations (ES, FR, AR), sentences, phonetics, and audio.



- Manual difficulty classification by the user.

- Review mode.

- No cross-device synchronization.

3. Functional Requirements (FR)

FR1 - Import: Load single-column CSV files. Automatic deduplication against existing database.
check that the file meets the requierements of a CSV file.

FR2 - Online Generation: Use of APIs to fetch translations, 3 example sentences, phonetics, and download an MP3 audio of the english word.

FR3 - Online Persistence: google cloud storage of audio files.

FR4 - Difficulty System: Categories (Difficult, Intermediate, Easy, not processed yet) with dynamic updating.

FR5 - Search: Global search engine by English term or difficulty level.

FR6 - Statistics: Dashboard showing learned words inside each of the four categories (Easy), difficult words, and medium.and not processed

4. Non-Functional Requirements (NFR)

NFR1 - Platform: Android 10 or higher.

NFR2 - Performance: Fluid support for 10,000 indexed records in online database per user.

NFR3 - Architecture: MVVM implementation using Room/SQLite for the future, not in this MVP

 

5. Database Structure

Software Requirement Specifications (SRS)

Project: VocabBuilder Android - v2.0

- ID (Primary Key)

- Word (English, Indexed)

- Translations (ES, FR, AR)

- Examples (1, 2, 3)

- Phonetic Transcription

- Audio File Path (ONLINE)

- Difficulty Level (0, 1, 2, NULL)

