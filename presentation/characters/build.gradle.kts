plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.ksp)
    alias(libs.plugins.hilt)
}

android {
    namespace = "com.pedroportugal.presentation.characters"
    compileSdk = 35

    defaultConfig {
        minSdk = 31
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
    buildFeatures {
        compose = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.3"
    }
    ksp {
        arg("compose-destinations.mode", "navgraphs")
        arg("compose-destinations.codeGenPackageName", namespace.toString())
        arg("compose-destinations.moduleName", "RickMortyCharacters")
    }
}

dependencies {
    ksp(libs.hilt.android.compiler)
    implementation(libs.hilt.android)
    implementation(libs.hilt.compose.navigation)
    implementation(libs.androidx.lifecycle.viewmodel.android)

    implementation(libs.androidx.material3)
    implementation(libs.coil.compose)
    implementation(libs.coil.network)

    implementation(libs.compose.destinations.core)
    ksp(libs.compose.destinations.ksp)

    implementation(libs.paging)
    implementation(libs.paging.compose)

    implementation(project(":core:navigation"))
    implementation(project(":core:network"))
    implementation(project(":core:resources"))
    implementation(project(":core:ui"))
    implementation(project(":domain:character"))
}