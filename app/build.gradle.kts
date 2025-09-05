plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}


android {
    namespace = "com.example.lifecyclev5"
    compileSdk = 35


    defaultConfig {
        applicationId = "com.example.lifecyclev5"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }


    buildFeatures {
        viewBinding = true
    }


    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}


dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.12.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")


// Lifecycle + Coroutines helpers
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.6")


// Jetpack DataStore for persistens efter app‑kill
    implementation("androidx.datastore:datastore-preferences:1.1.1")
}