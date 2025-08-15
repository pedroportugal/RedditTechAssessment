plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.ksp)
    alias(libs.plugins.hilt)
}

android {
    namespace = "com.pedroportugal.data.navigation"
    compileSdk = 35

    defaultConfig {
        minSdk = 31
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
}

dependencies {
    ksp(libs.hilt.android.compiler)
    implementation(libs.hilt.android)

    api(libs.compose.destinations.core)

    implementation(project(":core:navigation"))
}