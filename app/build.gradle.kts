import java.util.Properties
import java.io.FileInputStream
import java.nio.file.Paths
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    id("kotlin-parcelize")
    alias(libs.plugins.compose.compiler)
    id("kotlin-kapt")

}
val keystorePropertiesFile = rootProject.file("keystore.properties")
val keystoreProperties = Properties().apply {
    if (keystorePropertiesFile.exists()) {
        load(FileInputStream(keystorePropertiesFile))
    }
}
android {
    namespace = "com.example.pokemontestbyponomarenkoigor"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.pokemontestbyponomarenkoigor"
        minSdk = 29
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    signingConfigs {
        create("release") {
            storeFile = Paths.get(keystoreProperties.getProperty("storeFile")
                ?: error("storeFile not found in keystore.properties")).toFile()
            storePassword = keystoreProperties.getProperty("storePassword")
                ?: error("storePassword not found in keystore.properties")
            keyAlias = keystoreProperties.getProperty("keyAlias")
                ?: error("keyAlias not found in keystore.properties")
            keyPassword = keystoreProperties.getProperty("keyPassword")
                ?: error("keyPassword not found in keystore.properties")
        }
    }
    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            signingConfig = signingConfigs.getByName("release")
        }
        debug {
            isMinifyEnabled = false
            isShrinkResources = false
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    implementation(libs.androidx.material3.android)
    implementation(libs.androidx.foundation)
    implementation(libs.kotlinx.coroutines.android)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.activity.compose.v180)
    implementation(libs.androidx.lifecycle.runtime.compose.v262)
    implementation(libs.androidx.navigation.compose.v274)
    implementation(libs.coil.compose)
    implementation(libs.koin.android)
    implementation(libs.koin.androidx.compose)
    implementation(libs.retrofit)
    implementation(libs.androidx.room.common)
    implementation(libs.androidx.room.ktx)
    implementation(libs.androidx.room.runtime)
    kapt(libs.androidx.room.compiler)
    implementation(libs.retrofit2)
    implementation(libs.retrofit2.converter.gson)

    testImplementation(libs.mockk)
    androidTestImplementation(libs.mockk.android)
    testImplementation(kotlin("test"))
    testImplementation(libs.kotlinx.coroutines.test)
}