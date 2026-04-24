# beats-and-noise-generator-app

Kotlin Multiplatform centered monorepo scaffold for a beats/noise generator app.

## Modules

| Path | Role |
| --- | --- |
| `shared/` | Shared Kotlin Multiplatform domain layer and app bootstrap APIs. Owns cross-platform concepts and exposes an iOS framework. |
| `androidApp/` | Android app shell built with Jetpack Compose. Consumes `shared` and hosts Android-specific UI and future audio integration. |
| `iosApp/` | SwiftUI iOS app shell. Uses `shared` through the generated `SharedKit` framework and hosts Apple-native UI/audio integration. |

## What is scaffolded

- Root Gradle Kotlin DSL build with version catalog
- `shared` KMP module targeting Android and iOS
- Android Compose application wired to shared bootstrap APIs
- iOS SwiftUI application sources plus an `XcodeGen` project manifest
- Placeholder shared bootstrap/domain code that makes module boundaries explicit

## Repository layout

```text
.
├── androidApp/
│   ├── build.gradle.kts
│   └── src/main/
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/
├── iosApp/
│   ├── App/
│   ├── Resources/
│   └── project.yml
├── shared/
│   ├── build.gradle.kts
│   └── src/
├── build.gradle.kts
├── gradle.properties
└── settings.gradle.kts
```

## Local requirements

- JDK 17
- Android SDK
- Xcode for iOS builds
- `xcodegen` to materialize `iosApp.xcodeproj` from `iosApp/project.yml`

## Common commands

```bash
# Generate the Gradle wrapper if needed, then build shared + Android
./gradlew :shared:assemble
./gradlew :androidApp:assembleDebug

# Generate the iOS Xcode project
cd iosApp
xcodegen generate

# From Xcode, the pre-build script runs:
# ./gradlew :shared:embedAndSignAppleFrameworkForXcode
```

## Boundary notes

- Shared code should stay platform-agnostic and expose domain/application services only.
- Platform audio engines should live in `androidApp` and `iosApp`, with `shared` depending only on abstractions or stubbed contracts.
- UI remains native on each platform: Compose on Android, SwiftUI on iOS.
