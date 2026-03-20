# Application Flowcharts

This document outlines the operational flow of the Word Classification Mobile App, based on the whiteboard diagrams and technical specifications.

## 1. User Authentication Flow
This flow describes the initial entry into the application, including registration for new users.

```mermaid
graph TD
    Start([Launch App]) --> PhN[Input Phone Number]
    PhN --> DBCheck{In Database?}
    
    DBCheck -- Yes --> Welcome[Welcome Screen]
    DBCheck -- No --> Registration[Registration Screen]
    
    Registration --> RegInput[Enter Phone Number & Username]
    RegInput --> Accept{Accept Terms?}
    Accept -- No --> RegInput
    Accept -- Yes --> Welcome
    
    Welcome --> Menu[Menu Screen]
    Menu --> Logout([Logout])
    Logout --> Goodbye[Goodbye Screen: Work Summary]
```

---

## 2. Main Navigation & Word Management
The main menu provides access to core features: Word Import (Input), Initial Triaging (1st Time), and Practice (Review).

```mermaid
graph TD
    Menu[Menu Screen] --> Btn1[Input - Btn 1]
    Menu --> Btn2[1st Time - Btn 2]
    Menu --> Btn3[Review - Btn 3]
    Menu --> Btn4[Log Out - Btn 4]

    %% Input Flow
    Btn1 --> FileScreen[Input File Screen: Mode & Path]
    FileScreen --> CSVCheck{CSV Check Pass?}
    CSVCheck -- No --> ErrorMsg[Error Message]
    ErrorMsg --> FileScreen
    CSVCheck -- Yes --> APIProc[API Processing Logic]
    
    %% Triage/Review Commonalities
    APIProc --> Classify[Classify Words Screen]
    Btn2 --> DiffSelect[Difficulty Selection Screen]
    DiffSelect --> GCloudAccess[Access Google Cloud DB]
    GCloudAccess --> Classify
    
    %% Presentation and Interaction
    Classify --> Presentation[Word Presentation Screen]
    Presentation --> WordInfo[Eng Word, Phonetic, Audio, Context]
    WordInfo --> UserAction{Select Difficulty}
    
    UserAction -- ❌ --> UpdateDB[Update DB & Counter]
    UserAction -- ❔ --> UpdateDB
    UserAction -- ✅ --> UpdateDB
    UserAction -- 🔲 --> UpdateDB
    
    UpdateDB --> NextWord{More Words?}
    NextWord -- Yes --> Presentation
    NextWord -- No --> Menu
```

---

## 3. Data Processing Detail (Backend Interaction)
Detailed view of how words are processed once a CSV is uploaded or during manual classification.

```mermaid
graph LR
    subgraph External_API [Word Processing API]
        Proc[Logic: Translation, Context, Phonetics]
    end
    
    subgraph Storage [Cloud Infrastructure]
        DB[(Google Cloud Database)]
        Media[Google Cloud Storage: MP3]
    end

    CSV[User CSV Upload] --> API[API Processing]
    API --> Proc
    Proc --> Trans[Spanish, French, Arabic Translations]
    Proc --> Context[Context Phrases 1-3]
    Proc --> Phonetics[Phonetic & mp3 Generation]
    
    Trans --> Sync[Sync with DB]
    Context --> Sync
    Phonetics --> MediaSync[Sync MP3 to Storage]
    
    Sync --> DB
    MediaSync --> Media
```
