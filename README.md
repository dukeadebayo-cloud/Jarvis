# Jarvis Android

A lightweight native Android foundation for Jarvis, targeting the Samsung Galaxy A24 (4 GB RAM, Android 16).

## Current foundation
- Kotlin + Jetpack Compose
- Dark blue interface with blue/orange accents
- Home screen with orb and session-state UI
- Bottom navigation: Home, AI, Creator, Tasks, Settings
- Lightweight build configuration (no on-device LLM)

## Build environment
- Android Studio with Android SDK 36 installed
- JDK 17
- Gradle 8.13
- Android Gradle Plugin 8.13.2
- Kotlin 2.2.21

## Open the project
1. Extract the ZIP.
2. Open the `JarvisAndroid` folder in Android Studio.
3. Allow Gradle sync and install SDK 36 if prompted.
4. Connect the Galaxy A24 with USB debugging enabled.
5. Select the phone and press Run.

The Gradle wrapper properties are included. If your Android Studio installation reports that the wrapper launcher is missing, create wrapper scripts from a local Gradle 8.13 installation with `gradle wrapper --gradle-version 8.13`.

## Important
This is the initial UI/project foundation, not the completed assistant and not a final APK. The microphone, wake-word engine, Fish Audio, provider APIs, persistent memory, Android actions and creator integrations are not wired yet. They will be added and tested in later stages. Do not paste API keys into source code or share them in chat.
