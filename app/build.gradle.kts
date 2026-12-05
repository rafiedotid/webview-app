// Build file modul app — template WebView generik.
// SEMUA nilai aplikasi dibaca dari app-config.properties di root proyek.
// Jangan hardcode link / nama / package di file ini.
import java.util.Properties

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

// --- Baca app-config.properties (satu-satunya sumber pengaturan) ---
val configFile = rootProject.file("app-config.properties")
val config = Properties().apply {
    if (configFile.exists()) configFile.inputStream().use { load(it) }
}
fun cfg(key: String, default: String): String =
    (config.getProperty(key) ?: default).trim()
fun cfgBool(key: String, default: Boolean): Boolean =
    (config.getProperty(key) ?: default.toString()).trim().toBoolean()

val appId = cfg("APPLICATION_ID", "com.example.webviewapp")
val appName = cfg("APP_NAME", "WebView App")
val webviewUrl = cfg("WEBVIEW_URL", "https://example.com/")
val themeColor = cfg("THEME_COLOR", "#6879ED")
val splashColor = cfg("SPLASH_BACKGROUND_COLOR", "#FFFFFF")

android {
    // namespace mengikuti APPLICATION_ID di config, supaya package
    // aplikasi yang ter-install benar-benar berubah saat config diubah.
    // Folder kode Kotlin (com/miraipedia/app) TIDAK perlu diganti.
    namespace = appId
    compileSdk = 36

    defaultConfig {
        applicationId = appId
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        // Nama aplikasi & warna — dipakai di AndroidManifest / tema.
        resValue("string", "app_name", appName)
        resValue("color", "theme_color", themeColor)
        resValue("color", "splash_background_color", splashColor)

        // Semua pengaturan WebView — dibaca MainActivity dari BuildConfig.
        buildConfigField("String", "WEBVIEW_URL", "\"$webviewUrl\"")
        buildConfigField("String", "STATUS_BAR_STYLE", "\"${cfg("STATUS_BAR_STYLE", "auto")}\"")
        buildConfigField("String", "USER_AGENT", "\"${cfg("USER_AGENT", "")}\"")
        buildConfigField("boolean", "ENABLE_JAVASCRIPT", cfgBool("ENABLE_JAVASCRIPT", true).toString())
        buildConfigField("boolean", "ENABLE_DOM_STORAGE", cfgBool("ENABLE_DOM_STORAGE", true).toString())
        buildConfigField("boolean", "ENABLE_PULL_TO_REFRESH", cfgBool("ENABLE_PULL_TO_REFRESH", true).toString())
        buildConfigField("boolean", "ENABLE_SPLASH", cfgBool("ENABLE_SPLASH", true).toString())
        buildConfigField("boolean", "ENABLE_FILE_UPLOAD", cfgBool("ENABLE_FILE_UPLOAD", true).toString())
        buildConfigField("boolean", "ENABLE_DOWNLOAD", cfgBool("ENABLE_DOWNLOAD", true).toString())
        buildConfigField("boolean", "ENABLE_ZOOM", cfgBool("ENABLE_ZOOM", false).toString())
        buildConfigField("boolean", "ENABLE_CACHE", cfgBool("ENABLE_CACHE", true).toString())
        buildConfigField("boolean", "ALLOW_MIXED_CONTENT", cfgBool("ALLOW_MIXED_CONTENT", false).toString())
    }

    buildFeatures {
        buildConfig = true
    }

    // Signing release — hanya aktif kalau 4 env var keystore tersedia
    // (di GitHub Actions diisi dari Secrets, lihat workflow).
    // Kalau env tidak ada, build release tetap jalan tanpa ditandatangani.
    signingConfigs {
        create("release") {
            storeFile = file("release.keystore")
            storePassword = System.getenv("KEYSTORE_PASSWORD")
            keyAlias = System.getenv("KEY_ALIAS")
            keyPassword = System.getenv("KEY_PASSWORD")
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            if (System.getenv("KEYSTORE_PASSWORD") != null) {
                signingConfig = signingConfigs.getByName("release")
            }
        }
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
    implementation("androidx.swiperefreshlayout:swiperefreshlayout:1.1.0")
    implementation("com.google.android.material:material:1.12.0")
}
