plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}
android {
    namespace = "com.nexro.ultra"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.nexro.ultra"
        minSdk = 26
        targetSdk = 35
        versionCode = 5
        versionName = "0.5.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    buildFeatures { compose = true }
    kotlinOptions { jvmTarget = "17" }
}
dependencies {
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.activity:activity-compose:1.9.3")
    implementation(platform("androidx.compose:compose-bom:2024.10.01"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
    implementation("androidx.datastore:datastore-preferences:1.1.1")
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.2.1")
    androidTestImplementation("androidx.test:runner:1.6.2")
    debugImplementation("androidx.compose.ui:ui-tooling")
}


// Optional stable CI debug signing. Keep a unique signing key for this app.
val persistentDebugStoreFile = System.getenv("ANDROID_KEYSTORE_PATH")
val persistentDebugStorePassword = System.getenv("ANDROID_KEYSTORE_PASSWORD")
val persistentDebugKeyAlias = System.getenv("ANDROID_KEY_ALIAS")
val persistentDebugKeyPassword = System.getenv("ANDROID_KEY_PASSWORD")
val hasPersistentDebugSigning = !persistentDebugStoreFile.isNullOrBlank() && !persistentDebugStorePassword.isNullOrBlank() && !persistentDebugKeyAlias.isNullOrBlank() && !persistentDebugKeyPassword.isNullOrBlank() && file(persistentDebugStoreFile!!).isFile
android {
    if (hasPersistentDebugSigning) {
        signingConfigs.create("persistentDebug") {
            storeFile = file(persistentDebugStoreFile!!)
            storePassword = persistentDebugStorePassword
            keyAlias = persistentDebugKeyAlias
            keyPassword = persistentDebugKeyPassword
        }
        buildTypes.getByName("debug").signingConfig = signingConfigs.getByName("persistentDebug")
    }
}
