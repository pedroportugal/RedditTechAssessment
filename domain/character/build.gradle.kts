plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.ksp)
    alias(libs.plugins.hilt)
}

android {
    namespace = "com.pedroportugal.domain.character"
    compileSdk = 35

    defaultConfig {
        minSdk = 31
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)

    implementation(libs.moshi.core)
    ksp(libs.moshi.annotation.processor)

    ksp(libs.hilt.android.compiler)
    implementation(libs.hilt.android)

    implementation(libs.retrofit)

    implementation(libs.paging)

    implementation(project(":core:network"))
}