# WormAI Studio — fresh Android foundation

This is a new Kotlin + Jetpack Compose Android project, created from scratch.

## Current implemented foundation
- Premium dark dashboard shell with workspace navigation.
- Responsive Compose-based layout foundation.
- Voice input using Android speech recognition (Marathi locale requested).
- Local command input and honest local status messaging.
- Separate workspace entry points for Models, Agents, Multimodal Studio, Developer Lab, Automation, Memory and Security.
- GitHub Actions debug APK workflow.

## Not yet implemented
Cloud AI providers, local LLM runtime, agent orchestration, document/image/video generation, backend, persistent memory, browser automation, and APK project generation are not connected in this foundation. They require real provider integrations, secure credential handling, and additional implementation/testing. The UI deliberately does not pretend they are connected.

## Build
Use GitHub Actions workflow `WormAI Studio Android APK` to build a debug APK. The workflow installs Gradle 8.13 and runs `gradle :app:assembleDebug`.
For local builds, install JDK 17, Android SDK 36, and Gradle 8.13, then run:
`gradle :app:assembleDebug`

Do not put API keys in source code or the APK. Use a backend secret store or Android Keystore-backed configuration as appropriate.
