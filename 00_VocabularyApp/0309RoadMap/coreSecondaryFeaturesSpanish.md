# Core Features (MVP)

These are the essential components required for the launch of the Minimum Viable Product as defined in the project scope.

### Bulk Data Import (CSV)

* 
**Importance Rate:** 10/10 


* **Explanation:** This is the primary entry point for data. The system must allow users to upload single-column CSV files containing English words, ensuring automatic deduplication against the existing local database.



### Automated Content Generation

* 
**Importance Rate:** 10/10 


* 
**Explanation:** Upon import, the app must automatically fetch linguistic data via APIs, including translations in Spanish, French, and Arabic; three example sentences; phonetic transcriptions; and MP3 audio files for pronunciation.



### Local/Offline Storage

* 
**Importance Rate:** 9/10 


* 
**Explanation:** To ensure 100% offline functionality after the initial data fetch, all generated metadata and audio files must be stored locally using Room/SQLite architecture.



### Basic Classification & Study Mode

* 
**Importance Rate:** 9/10 


* 
**Explanation:** Users must be able to classify words into three categories (Difficult ❌, Intermediate ❔, and Easy ✅) through a dedicated interface that allows for filtering and random word review.



---

# Secondary Features (Future Versions)

These features represent the long-term product evolution and are not strictly necessary for the initial release.

### Cloud Synchronization

* 
**Importance Rate:** 6/10 


* 
**Explanation:** While the current scope explicitly states no cross-device synchronization, adding a cloud backend in the future would allow users to access their 50,000+ word database from any device.



### User Authentication & Profiles

* 
**Importance Rate:** 5/10 


* 
**Explanation:** Although currently considered optional, a login system would be required to support cloud storage and personalized learning statistics across different platforms.



### Social Sharing & Collaboration

* **Importance Rate:** 4/10
* 
**Explanation:** This would enable students to share custom word lists or progress reports with peers, though it is not part of the core "offline-first" individual learning experience.



### Advanced Gamification

* **Importance Rate:** 3/10
* 
**Explanation:** Future iterations could include experience points (XP), daily streaks, or competitive leaderboards to increase user engagement beyond the basic "Test Mode" and statistics dashboard.



---