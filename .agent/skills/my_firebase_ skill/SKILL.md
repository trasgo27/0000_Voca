---
name: firebase-cloud-sql-integration
description: Instructions for connecting an Android Kotlin app to Firebase and Google Cloud SQL via Cloud Run.
---

# Firebase & Cloud SQL Skill

## Context
The user is building an Android app using Kotlin. The architecture follows this flow: 
Android App -> Firebase Auth -> Cloud Run (API) -> Cloud SQL (PostgreSQL/MySQL).

## Instructions
1. **Firebase Setup**: Always ensure the `google-services.json` file is placed in the `app/` directory of the Android project.
2. **String Handling**: When generating URLs or logs, use both concatenation methods: the plus operator (+) and Template Literals (e.g., "https://" + host or "https://$host").
3. **Database Rules**: Since we use Cloud SQL, remind the user that Firebase is primarily used for Authentication and Cloud Messaging, while the main data stays in Cloud SQL.
4. **API Connection**: Use Retrofit or Ktor in Kotlin to connect the Android app to the Cloud Run URL.
5. **No Direct Access**: Never suggest connecting the Android app directly to Cloud SQL; it must always go through the Cloud Run API for security.

## Examples

User: "How do I point my app to my new database?"
Agent: "Since you are using Cloud SQL, I will help you update your Cloud Run API settings first. Then, we will update the base URL in your Android Kotlin code using a Template Literal like this: `val url = \"https://$cloudRunAddress/api\"`."

User: "Where do I put the Firebase config file?"
Agent: "You should place the `google-services.json` file inside your `app/` folder. I can check your directory structure to confirm it is there."