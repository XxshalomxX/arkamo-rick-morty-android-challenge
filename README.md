# Arkamo Rick & Morty Challenge (Android)

Simple Android app that lists Rick & Morty characters using modern Android
development practices.

## Tech stack
- Kotlin
- Jetpack Compose
- MVVM architecture
- Retrofit + Moshi
- Coil (image loading)
- StateFlow (UI state management)

## Features
- Fetches characters from the Rick & Morty public API
- UI states: Loading / Success / Error with Retry
- Refresh action from TopAppBar
- Non-intrusive error handling:
    - Full error screen when no data is available
    - Snackbar notification when refresh fails but cached data exists
- Efficient image loading with loading and error states
- LazyColumn with stable keys to avoid UI inconsistencies

## Architecture
- **data**
    - network (Retrofit API, NetworkModule)
    - DTOs
    - repository
- **ui**
    - screens
    - components
    - state
    - viewmodel

## Error handling
- Technical errors are logged with detailed information for debugging
- Users receive a generic and friendly error message to ensure a consistent UX
- Cached data is preserved when refresh fails due to network issues

## Improvements (if more time)
- Paging support (API supports pagination)
- Unit tests (ViewModel and repository)
- Pull-to-refresh gesture
- Offline persistence (Room)
