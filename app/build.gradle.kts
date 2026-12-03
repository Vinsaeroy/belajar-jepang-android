plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "id.jepang.belajar"
    compileSdk = 34

    defaultConfig {
        // applicationId BARU (v1.12): id.bisakejepang — supaya APK ini
        // terpasang sebagai aplikasi terpisah dan bisa di-install TANPA
        // menghapus aplikasi lama (id.jepang.belajar). Android menolak
        // update menimpa kalau tanda tangan beda, sedangkan kunci lama
        // sudah hilang bersama runner GitHub; dengan ID paket berbeda,
        // tidak ada lagi bentrok tanda tangan. Konsekuensi: progres
        // (streak, skor ujian) di aplikasi lama TIDAK pindah ke yang
        // baru — aplikasi baru mulai dari nol. namespace tetap
        // id.jepang.belajar (hanya identitas internal kode).
        applicationId = "id.bisakejepang"
        minSdk = 24
        targetSdk = 34
        versionCode = 13
        versionName = "1.12"
    }

    // Kunci tanda tangan TETAP: semua build (di GitHub Actions mana pun)
    // memakai keystore yang sama (app/debug.keystore, kredensial debug
    // standar "android") supaya update APK baru bisa dipasang menimpa
    // versi lama tanpa bentrok tanda tangan. Sebelum ini tiap runner
    // memakai debug keystore buatannya sendiri sehingga update sering
    // ditolak Android ("signatures do not match").
    signingConfigs {
        getByName("debug") {
            storeFile = file("debug.keystore")
            storePassword = "android"
            keyAlias = "androiddebugkey"
            keyPassword = "android"
        }
    }

    buildTypes {
        debug {
            signingConfig = signingConfigs.getByName("debug")
        }
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    buildFeatures {
        compose = true
    }
}

dependencies {
    val composeBom = platform("androidx.compose:compose-bom:2024.09.00")
    implementation(composeBom)
    androidTestImplementation(composeBom)

    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.5")
    implementation("androidx.activity:activity-compose:1.9.2")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.navigation:navigation-compose:2.7.7")

    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")
}
