# LifeSideQuest

LifeSideQuest is a gamified habit and productivity tracker built with Kotlin, Jetpack Compose, Clean Architecture, MVVM, Room, and Hilt.

## Stack
- Kotlin 100%
- Jetpack Compose (Material 3)
- MVVM + Clean Architecture
- Room Database
- Hilt DI
- Coroutines + Flow
- Navigation Compose
- DataStore Preferences
- WorkManager (daily reminders)

## Setup
1. Open this folder in Android Studio Ladybug+.
2. Ensure JDK 17 is configured.
3. Let Gradle sync and run `app`.

## Test
- `./gradlew :app:testDebugUnitTest`

## Package Structure
- `core/` UI components, theme, utilities
- `data/` Room entities/DAOs, mappers, repositories
- `domain/` models, repository contracts, use cases
- `feature/` onboarding, dashboard, quest, character, achievement, settings
- `navigation/` app routes and root graph

## Notes
- Starter data (character, quests, achievements) is initialized on app startup.
- Daily reminder notifications are optional and can be toggled in Settings.
