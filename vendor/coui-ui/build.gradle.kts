// Copyright 2025, compose-coui-ui contributors
// SPDX-License-Identifier: Apache-2.0
plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.android.kmp.library)
    alias(libs.plugins.compose.compiler)
}

kotlin {
    android {
        namespace = "io.github.suqi8.coui.kmp.ui"
        compileSdk {
            version = release(37) { minorApiLevel = 2 }
        }
        minSdk = 26
        androidResources.enable = true
    }
    jvmToolchain(25)
    sourceSets {
        commonMain.dependencies {
            api(libs.coui.core)
            api(libs.coui.squircle)
            api(libs.androidx.compose.foundation)
            implementation(libs.androidx.navigationevent.compose)
            implementation(libs.compose.window.size)
            implementation(libs.materialKolor.utilities)
        }
    }
}
