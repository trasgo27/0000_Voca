# Core Features (MVP)

These are the essential functionalities required for the initial launch to deliver the primary value of the application as defined in the technical scope.

### Bulk CSV Data Import

* **Importance Rate:** 10/10
* **Explanation:** The cornerstone of the app. It allows users to feed the system with single-column English word lists. It must include logic to discard duplicates and merge new entries with the existing local database.

### Automated Multi-Language Content Generation

* **Importance Rate:** 10/10
* **Explanation:** The app's main differentiator. For every word, the system must use external APIs to generate translations (Spanish, French, Arabic), three unique example sentences, written phonetic transcriptions, and audio pronunciation files.

### 3-Tier Classification System (❌, ❔, ✅)

* **Importance Rate:** 9/10
* **Explanation:** The primary interaction model for the user. It allows for immediate labeling of words into "Not Learned," "Uncertain," or "Mastered" with a single tap on the corresponding icon.

### Category Filtering & Navigation

* **Importance Rate:** 9/10
* **Explanation:** A fundamental utility that allows users to segment their 5,000+ word database. Users can select a specific icon from the menu to study only the words within that difficulty level.

### Local Persistence & Offline Support

* **Importance Rate:** 8/10
* **Explanation:** Essential for a learning tool. Once the content is generated via API, all text and audio data must be stored on the device so the user can study anywhere without an internet connection.

---

# Secondary Features (Future Versions)

These features enhance the user experience and long-term scalability but are not required for the initial functional release.

### Cloud Synchronization

* **Importance Rate:** 6/10
* **Explanation:** Enables users to maintain their word database across multiple Android devices. It would require a backend infrastructure currently outside the MVP scope.

### User Authentication & Profiles

* **Importance Rate:** 5/10
* **Explanation:** Necessary for securing user data in the cloud and offering personalized learning reports. It acts as a gateway for any future social or subscription-based features.

### Social Sharing & Collaboration

* **Importance Rate:** 4/10
* **Explanation:** Allows students to share specific word lists or achievement milestones with others. While beneficial for growth, it is secondary to the individual learning process.

### Advanced Gamification

* **Importance Rate:** 3/10
* **Explanation:** Implementation of streaks, points, or badges to increase long-term retention. It builds upon the existing "Test Mode" but is not critical for the utility of the app.

---

