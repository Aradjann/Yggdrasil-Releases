plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "de.yggdrasil.radio"
    compileSdk = 34
    val runNumber: String? = System.getenv("GITHUB_RUN_NUMBER")

    // Fester Schlüssel: jede neue APK ist gleich signiert -> Update ohne Deinstallieren
    signingConfigs {
        create("yggdrasil") {
            storeFile = file("yggdrasil.keystore")
            storePassword = "yggdrasil"
            keyAlias = "yggdrasil"
            keyPassword = "yggdrasil"
        }
    }

    defaultConfig {
        applicationId = "de.yggdrasil.radio"
        minSdk = 26
        targetSdk = 34
        // Zeitbasiert: wird mit jedem Build automatisch größer
        versionCode = (System.currentTimeMillis() / 1000L).toInt()
        versionName = if (runNumber != null) "1.0.$runNumber" else "1.0-dev"
    }

    buildTypes {
        getByName("debug") {
            signingConfig = signingConfigs.getByName("yggdrasil")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}

dependencies {
    implementation("androidx.media3:media3-exoplayer:1.4.1")
    implementation("androidx.media3:media3-session:1.4.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.4")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-guava:1.8.1")
}
