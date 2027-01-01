plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "vn.anh.vietvoicefloat"
    compileSdk = 35
    defaultConfig {
        applicationId = "vn.anh.vietvoicefloat"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
        compileOptions {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
        }
    }
}
