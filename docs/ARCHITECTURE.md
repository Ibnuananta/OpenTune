# Architecture

OpenTune uses a simple MVVM architecture for the MVP.

```text
UI Layer
├── HomeScreen
├── Glass components
└── Theme

ViewModel Layer
└── MusicViewModel

Data Layer
├── MusicRepository
└── JamendoApi

Playback Layer
└── PlayerManager
```

## UI Layer

The UI is built with Jetpack Compose. Screens should be stateless where possible and receive state/events from ViewModels.

## ViewModel Layer

`MusicViewModel` owns screen state and handles user actions such as searching and selecting tracks.

## Data Layer

`MusicRepository` is responsible for fetching tracks from legal APIs. The initial scaffold is Jamendo-ready.

## Playback Layer

`PlayerManager` wraps Media3 ExoPlayer. Future work should make it lifecycle-aware and later move background playback to a `MediaSessionService`.

## Rules

- UI should not call Retrofit directly.
- ViewModels should not know Android `Context` unless required.
- API keys must stay outside Git history.
- Playback code must use legal audio URLs only.
