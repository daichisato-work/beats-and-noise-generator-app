package com.daichisato.beatsandnoise.shared

import kotlin.test.Test
import kotlin.test.assertTrue

class SharedBootstrapTest {
    @Test
    fun moduleBoundaryDescribesAllSurfaces() {
        val boundary = SharedBootstrap().moduleBoundary()

        assertTrue(boundary.shared.contains("Domain models"))
        assertTrue(boundary.android.contains("Jetpack Compose"))
        assertTrue(boundary.ios.contains("SwiftUI"))
    }
}
