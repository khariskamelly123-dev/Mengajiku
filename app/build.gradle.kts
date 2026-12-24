plugins {
    alias(libs.plugins.android.application)
    //json firebase
    id("com.google.gms.google-services")
}

android {
    namespace = "com.example.mengajiku"

    compileSdk = 37

    buildFeatures {
        viewBinding = true
    }

    defaultConfig {
        applicationId = "com.example.mengajiku"
        minSdk = 24

        targetSdk = 37

        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)
    implementation("androidx.core:core-splashscreen:1.0.1")
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)


    // --- FIREBASE ---
    implementation(platform("com.google.firebase:firebase-bom:32.8.1"))

    // Firebase Analytics (bawaan)
    implementation("com.google.firebase:firebase-analytics")

    // Firebase Auth untuk Login/Register
    implementation("com.google.firebase:firebase-auth")
}