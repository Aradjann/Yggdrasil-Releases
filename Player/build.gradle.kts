plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "de.yggdrasil.player"
    compileSdk = 35
    val runNumber: String? = System.getenv("GITHUB_RUN_NUMBER")

    // Fester Schlüssel: Updates lassen sich ohne Deinstallieren installieren
    signingConfigs {
        create("ygg") {
            storeFile = file("yggdrasil-player.keystore")
            storePassword = "yggdrasil"
            keyAlias = "yggdrasil"
            keyPassword = "yggdrasil"
        }
    }

    defaultConfig {
        applicationId = "de.yggdrasil.player"
        minSdk = 26
        targetSdk = 34
        versionCode = (System.currentTimeMillis() / 1000L).toInt()
        versionName = if (runNumber != null) "1.0.$runNumber" else "1.0-dev"
        ndk { abiFilters.add("arm64-v8a"); abiFilters.add("armeabi-v7a") }   // Handy (64 Bit) + viele TVs (32 Bit)
    }

    buildTypes {
        getByName("debug") { signingConfig = signingConfigs.getByName("ygg") }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
        isCoreLibraryDesugaringEnabled = true
    }
    kotlinOptions { jvmTarget = "17" }
    packaging {
        jniLibs { useLegacyPackaging = true }   // nötig für yt-dlp/ffmpeg
        resources {
            excludes += listOf("META-INF/LICENSE*", "META-INF/NOTICE*", "META-INF/DEPENDENCIES", "META-INF/AL2.0", "META-INF/LGPL2.1")
        }
    }
}

dependencies {
    implementation("com.github.TeamNewPipe:NewPipeExtractor:v0.27.1")
    coreLibraryDesugaring("com.android.tools:desugar_jdk_libs_nio:2.1.5")
    implementation("androidx.media3:media3-exoplayer:1.4.1")
    implementation("androidx.media3:media3-session:1.4.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.4")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-guava:1.8.1")
    implementation("io.github.junkfood02.youtubedl-android:library:0.18.1")
    implementation("io.github.junkfood02.youtubedl-android:ffmpeg:0.18.1")
}
