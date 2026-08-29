# TDD App

An Android training project based on the **Android TDD Masterclass** Udemy course by **Petros Efthymiou**.

This repository follows the course idea and feature set, but rebuilds the sample with a cleaner structure and a more modern Android stack. The original course already introduces Jetpack Compose in places; this version moves the UI fully to Compose and keeps the layers easier to reason about while practicing test-driven development.

## What This App Does

The app displays music playlists and lets the user open a playlist details screen.

Current flow:

- Load playlists from a local API.
- Render loading, success, and error UI states.
- Navigate from the playlists screen to playlist details.
- Load and display playlist details.

## Why This Version Exists

This is my personal implementation of the course project with a few deliberate changes:

- Fully Jetpack Compose UI instead of a partial Compose setup.
- Cleaner package structure around `data`, `domain`, and `presentation`.
- Hilt-based dependency injection.
- Navigation handled with Navigation Compose.
- Focused unit and instrumentation tests around the app's behavior.
- Newer Android, Kotlin, Compose, Retrofit, Hilt, and Gradle versions.

## Tech Stack

- Kotlin
- Jetpack Compose
- Material 3
- Navigation Compose
- ViewModel + lifecycle-aware state collection
- Kotlin Coroutines
- Hilt
- Retrofit + Gson converter
- JUnit
- Mockito / Mockito Kotlin
- Espresso
- Compose UI testing

## Project Structure

```text
app/src/main/java/com/example/tddapp
├── data
│   ├── dto
│   ├── mapper
│   ├── repository
│   └── service
├── di
├── domain
│   ├── entity
│   ├── repository
│   ├── service
│   └── usecase
├── presentation
│   ├── mapper
│   ├── navigation
│   ├── playlistdetails
│   └── playlists
└── ui/theme
```

## Local API

The app expects a local backend running on the host machine at:

```text
http://10.0.2.2:2999/
```

This address is the Android emulator alias for the development machine. The app currently calls:

- `GET /playlists`
- `GET /playlist-details/{id}`

Make sure the local API is running before launching the app on an emulator.

## Getting Started

1. Open the project in Android Studio.
2. Let Gradle sync the project.
3. Start the local playlist API on port `2999`.
4. Run the `app` configuration on an Android emulator or device.

## Running Tests

Run local unit tests:

```bash
./gradlew testDebugUnitTest
```

Run instrumentation and Compose UI tests:

```bash
./gradlew connectedDebugAndroidTest
```

Generate debug coverage:

```bash
./gradlew createDebugCoverageReport
```

## Notes

This repository is a learning project, not an official course repository. Credit for the original training concept belongs to Petros Efthymiou and his Android TDD Masterclass on Udemy. This version is my own implementation with a cleaner architecture and fully Compose-based presentation layer.
