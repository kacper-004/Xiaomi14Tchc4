plugins {
    id("com.android.application")
}

android {
    namespace = "com.kacperports.chargectl"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.kacperports.chargectl"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.1"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            // signed with the debug key so the APK installs without extra setup
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
