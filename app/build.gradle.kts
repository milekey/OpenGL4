plugins {
    id("com.android.application")
}

android {
    namespace = "com.scaredeer.opengl"
    compileSdk {
        version = release(37) {
            minorApiLevel = 1
        }
    }


    defaultConfig {
        applicationId = "com.scaredeer.opengl4"
        minSdk = 30
        targetSdk = 37
        versionCode = 1
        versionName = "20261130"
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation("com.google.android.material:material:1.14.0")
}