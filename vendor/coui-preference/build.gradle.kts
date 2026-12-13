// Copyright 2026, compose-coui-ui contributors
// SPDX-License-Identifier: Apache-2.0
plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.android.kmp.library)
    alias(libs.plugins.compose.compiler)
}

kotlin {
    android {
        namespace = "io.github.suqi8.coui.kmp.preference"
        compileSdk {
            version = release(37) { minorApiLevel = 2 }
        }
        minSdk = 26
    }
    jvmToolchain(25)
    sourceSets {
        commonMain.dependencies {
            api(project(":coui-ui"))
            api(libs.androidx.compose.foundation)
        }
    }
}
