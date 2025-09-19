plugins {
        id("com.android.application")
        id("org.jetbrains.kotlin.android")
        id("org.jetbrains.kotlin.plugin.compose") version "2.0.0" // ⬅️ WAJIB
    }

android {
    namespace = "com.example.tugas2_pam_raficahyaprastawa"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.tugas2_pam_raficahyaprastawa"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildFeatures {
        compose = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.3"
    }

    kotlinOptions {
        jvmTarget = "1.8"
    }
}

dependencies {
    dependencies {
        // Compose BOM
        implementation(platform("androidx.compose:compose-bom:2024.09.00"))
        implementation("com.google.android.material:material:1.9.0")


        // Jetpack Compose
        implementation("androidx.compose.ui:ui")
        implementation("androidx.compose.ui:ui-graphics")
        implementation("androidx.compose.ui:ui-tooling-preview")
        implementation("androidx.compose.material3:material3") // ⬅️ WAJIB biar Theme.Material3 ada

        implementation("androidx.activity:activity-compose:1.9.3")
        implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.6")

        debugImplementation("androidx.compose.ui:ui-tooling")
        debugImplementation("androidx.compose.ui:ui-test-manifest")
    }
}

