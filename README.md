# Nimma-Guru - Community Mentorship App

**Project Title 18: Android App Development using GenAI - Nimma-Guru (Education)**

## Problem Statement
Retired professionals in villages want to "Give Back" by tutoring, but there is no way to connect these "Voluntary Teachers" with students needing after-school help.

## Vision
Nimma-Guru is a "Community Mentorship" app that connects retired teachers/engineers (Gurus) with local students. It's a non-commercial directory where mentors list their skills and free hours for weekend classes at community centers.

## Features

### 1. Guru Profile
- List skills (Math, Science, Carpentry, Music, etc.)
- Set available free hours for teaching
- Easy-to-edit interface for elderly users

### 2. Search (Skill Filter)
- Students find mentors in their village/street
- Filter by skill using ChipGroups
- Search by name, village, or skill

### 3. Class Calendar
- View upcoming local sessions at "Samudaya Bhavana"
- Filter sessions by date
- See seat availability

### 4. Appreciation (Thank You)
- Students post "Thank You" notes for their Gurus
- Wall of Fame for top mentors
- Community recognition system

## Tech Stack
- **Language:** Kotlin + Java
- **Architecture:** MVVM (Model-View-ViewModel)
- **UI:** Material Design 3, ChipGroups, RecyclerView
- **Navigation:** Jetpack Navigation Component
- **State Management:** LiveData + ViewModel
- **Storage:** JSON (local assets + internal storage)
- **Image Loading:** Coil

## Build & Run
```bash
# Open in Android Studio and run, OR:
cd NimmaGuru
./gradlew assembleDebug
./gradlew installDebug
```

## Project Structure
```
app/src/main/
├── java/com/nimmaguru/
│   ├── MainActivity.kt
│   ├── adapters/          (GuruAdapter, SessionAdapter, AppreciationAdapter, TopGuruAdapter)
│   ├── fragments/         (Home, Search, Calendar, Appreciation, GuruDetail, GuruProfile)
│   ├── models/            (Guru, Session, Appreciation, Skill)
│   ├── viewmodels/        (Home, Search, Calendar, Appreciation)
│   └── utils/             (JsonDataManager)
├── assets/                (gurus.json, sessions.json, appreciations.json, skills.json)
└── res/
    ├── layout/            (XML layouts for all screens)
    ├── navigation/        (nav_graph.xml)
    ├── drawable/          (Vector icons and backgrounds)
    ├── values/            (colors, strings, themes, dimens)
    └── menu/              (bottom_nav_menu.xml)
```

## Impact Goals
- **Quality Education:** Supplementing school learning with expert community knowledge
- **Active Aging:** Giving retirees a meaningful way to contribute
- **Knowledge Society:** Creating a culture of "Gyaan-Daan" (Knowledge Sharing)
