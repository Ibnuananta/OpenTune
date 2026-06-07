# OpenTune

**OpenTune** is an open-source Android music streaming app with a futuristic **GlassMorPrism** interface: glassmorphism cards, prism gradients, soft glow accents, and a clean music-first experience.

> Status: early MVP scaffold. The repository is ready for Android/Kotlin development and is designed to stream from legal music APIs such as Jamendo or other properly licensed sources.

## Vision

OpenTune aims to become a beautiful, transparent, and community-driven music streaming client for Android.

The project focuses on:

- Legal online music streaming
- Modern Android development with Kotlin and Jetpack Compose
- Media playback powered by AndroidX Media3 / ExoPlayer
- A unique GlassMorPrism visual identity
- Open-source friendly contribution workflow

## MVP Features

- GlassMorPrism home screen
- Online track search architecture
- Music list UI
- Mini-player UI
- Media3 playback manager scaffold
- Jamendo API-ready repository layer
- GitHub Actions Android build workflow
- Open-source documentation and contribution files

## Planned Features

- Full Jamendo API integration
- Background playback service
- Media notification controls
- Favorites
- Recently played
- Playlist support
- Artist and album pages
- Offline metadata cache
- F-Droid-ready release metadata

## Tech Stack

| Area | Technology |
| --- | --- |
| Language | Kotlin |
| UI | Jetpack Compose + Material 3 |
| Audio | AndroidX Media3 / ExoPlayer |
| API | Retrofit |
| Architecture | MVVM |
| Build | Gradle Kotlin DSL |
| CI | GitHub Actions |
| License | Apache-2.0 |

## Legal Notice

OpenTune does **not** host, scrape, bypass DRM, or download copyrighted music from unauthorized services. The app is designed for legal music sources only, such as:

- Jamendo API
- User-owned streaming endpoints
- Public-domain or Creative Commons catalogs
- Licensed music APIs

Do not submit code that enables piracy, DRM bypassing, or unauthorized downloading from commercial platforms.

## Repository Structure

```text
OpenTune/
├── .github/
│   ├── ISSUE_TEMPLATE/
│   ├── pull_request_template.md
│   └── workflows/
├── app/
│   ├── build.gradle.kts
│   ├── proguard-rules.pro
│   └── src/main/
│       ├── AndroidManifest.xml
│       └── java/com/ibnu/opentune/
├── docs/
├── gradle/libs.versions.toml
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── CONTRIBUTING.md
├── CODE_OF_CONDUCT.md
├── SECURITY.md
├── LICENSE
└── README.md
```

## Setup

### 1. Clone repository

```bash
git clone https://github.com/Ibnuananta/OpenTune.git
cd OpenTune
```

### 2. Requirements

You can develop with Android Studio or without it.

Minimum requirements:

- JDK 17
- Android SDK
- Gradle installed locally, or generate the Gradle wrapper later
- Android platform SDK 35

### 3. Add local API config

Create `local.properties` in the project root:

```properties
JAMENDO_CLIENT_ID=your_jamendo_client_id_here
```

Do not commit `local.properties`.

### 4. Build debug APK

If you have Gradle installed:

```bash
gradle assembleDebug
```

After generating and committing the Gradle wrapper, you can use:

```bash
./gradlew assembleDebug
```

On Windows:

```bash
gradlew.bat assembleDebug
```

## Development Roadmap

See [`docs/ROADMAP.md`](docs/ROADMAP.md).

## Architecture

See [`docs/ARCHITECTURE.md`](docs/ARCHITECTURE.md).

## Design System

See [`docs/DESIGN_SYSTEM.md`](docs/DESIGN_SYSTEM.md).

## Contributing

Contributions are welcome. Read [`CONTRIBUTING.md`](CONTRIBUTING.md) before opening a pull request.

## License

OpenTune is released under the Apache License 2.0. See [`LICENSE`](LICENSE).
