plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.ksp)
    alias(libs.plugins.hilt)
}

android {
    namespace = "com.pedroportugal.data.character"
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

    ksp(libs.hilt.android.compiler)
    implementation(libs.hilt.android)

    implementation(libs.retrofit)
    implementation(libs.retrofit.moshi.converter)

    implementation(libs.paging)

    implementation(project(":core:network"))
    implementation(project(":domain:character"))
}