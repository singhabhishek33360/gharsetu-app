plugins { id("com.android.application") }

android {
    namespace = "com.gharsetu.app"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.gharsetu.app"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0.0"
    }

    // The web app in /docs is the single source: GitHub Pages serves it and the APK bundles it.
    sourceSets["main"].assets.srcDirs("../docs")

    buildTypes {
        release { isMinifyEnabled = false }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies { implementation("androidx.webkit:webkit:1.12.1") }
