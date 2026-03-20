Software Requirements Specification (SRS)
AI Vocabulary Learning Mobile Application

1. Introduction

This document describes the Software Requirements Specification (SRS) for a mobile application
designed to help users classify English words. The application allows users to upload word lists,
automatically enrich them with linguistic information, and classify words into 3 different levels, through a simple classification system. This document is intended for developers, product managers,
designers, and stakeholders involved in the development of the system.

2. Scope

The application is an Android mobile app that enables users to import English vocabulary lists and
automatically generate translations, example sentences, and pronunciation data. Users can classify
words according to their learning status and filter vocabulary based on those classifications. The
system focuses on simplicity, efficient vocabulary classification, and automatic language processing
features.
When online the system use Google infrastructure for the user online database, for the API to process the English Word and for maybe also for downloading mp3 file with audio English word.
3. Stakeholders

Primary stakeholders include: (cid:127) End Users – individuals learning English vocabulary (cid:127) Product
Owner – responsible for product direction (cid:127) Development Team – software engineers implementing
the application (cid:127) UX/UI Designers – responsible for the interface design

4. User Type

The system supports a single user role: (cid:127) Standard User – can upload CSV files as vocabulary lists, view
generated information, classify words, and filter word lists.

5. Functional Requirements

The system shall provide the following functionality:

User can upload a CSV file containing English words.

Each row of the CSV file represents one vocabulary word.

The system stores imported words in the user's vocabulary database.

Users can upload multiple CSV files over time.

New words are appended to the existing vocabulary list after checking that they are not repeated.

(cid:127)
(cid:127)
(cid:127)
(cid:127)
(cid:127)
6. Word Information Generation

For every imported English word, the system automatically generates linguistic data.

Spanish translation

French translation

Arabic translation

Three example sentences containing the word

Phonetic pronunciation (written)

Audio pronunciation file

7. Word Classification

Users can classify each word into one of three learning states using icon buttons.

n Red cross – word not learned
n Yellow question mark – uncertain word
n Green check – mastered word

8. Filtering and Navigation

Users can filter their vocabulary list based on difficulty status.

Display only words marked n
Display only words marked n
Display only words marked n

9. NonnFunctional Requirements

The system must satisfy several quality attributes required for production software.

Application must run on Android 10 or higher

Application must support at least 5,000 stored words

UI response time must remain under 5 seconds

System must maintain data persistence locally or in cloud storage

System should handle offline viewing of previously loaded words

Online database google cloud infrastructure.

10. System Architecture Overview

(cid:127)
(cid:127)
(cid:127)
(cid:127)
(cid:127)
(cid:127)
(cid:127)
(cid:127)
(cid:127)
(cid:127)
(cid:127)
(cid:127)
(cid:127)
(cid:127)
(cid:127)
(cid:127)
(cid:127)
The system will follow a basic mobile application architecture composed of: (cid:127) Android mobile
client (cid:127) Backend API service (cid:127) Google Cloud database (cid:127) Google online AI services for translation and sentence generation
(cid:127) Audio will be downloaded 

11. Data Model (Simplified)

The core database entities include:

User (user_id, account_data)

(cid:127) Word (word_id, english_word, phonetic_pronunciation)

Translations (word_id, spanish, french, arabic)

Sentences (word_id, sentence_1, sentence_2, sentence_3)

Audio (word_id, audio_file_path)

Classification (word_id, status)

12. User Interface Requirements

The application will include the following main screens:

Vocabulary list screen

CSV upload screen

(cid:127) Word details screen
Category filter menu

Settings screen

13. Security Requirements

The application must follow basic mobile security best practices.

Secure storage of local data

Optional user authentication

Protection against malicious file uploads

Secure API communication using HTTPS

14. Performance Requirements

The system must provide fast and responsive user interaction.

(cid:127) Word processing after CSV upload must complete within 10 seconds for 500 words

Vocabulary scrolling must remain smooth for large lists

(cid:127)
(cid:127)
(cid:127)
(cid:127)
(cid:127)
(cid:127)
(cid:127)
(cid:127)
(cid:127)
(cid:127)
(cid:127)
(cid:127)
(cid:127)
(cid:127)
Audio playback must start within 1 second

15. Acceptance Criteria

The system will be considered complete when the following criteria are met:

Users can upload CSV vocabulary lists successfully

Translations and sentences are automatically generated

Users can classify words using three icon buttons

Filtering correctly displays words by category

Audio pronunciation plays correctly

(cid:127)
(cid:127)
(cid:127)
(cid:127)
(cid:127)
(cid:127)
