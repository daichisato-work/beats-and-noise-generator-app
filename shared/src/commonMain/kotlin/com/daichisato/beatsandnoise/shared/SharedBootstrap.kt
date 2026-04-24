package com.daichisato.beatsandnoise.shared

class SharedBootstrap {
    fun appName(): String = "Beats & Noise Generator"

    fun platformSummary(): String =
        "Shared core ready on ${platformName()}."

    fun audioStatus(): String =
        "Audio engines are stubbed for now; native playback and synthesis stay in platform modules."

    fun moduleBoundary(): ModuleBoundary =
        ModuleBoundary(
            shared = "Domain models, app bootstrap, sequencing rules, and cross-platform contracts.",
            android = "Jetpack Compose UI, Android lifecycle wiring, and future Android audio engine.",
            ios = "SwiftUI UI, Apple platform integration, and future Core Audio/AVFoundation engine.",
        )
}
