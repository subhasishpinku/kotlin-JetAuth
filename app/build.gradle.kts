    plugins {
        alias(libs.plugins.android.application)
        alias(libs.plugins.kotlin.android)
        alias(libs.plugins.kotlin.compose)
        alias(libs.plugins.hilt)
        alias(libs.plugins.protobuf)
        alias(libs.plugins.ksp)
        id(libs.plugins.kotlin.serialization.get().pluginId)
    }

    android {
        namespace = "com.online.jetauth"
        compileSdk = 35

        defaultConfig {
            applicationId = "com.online.jetauth"
            minSdk = 24
            targetSdk = 34
            versionCode = 1
            versionName = "1.0"

            testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        }

        buildTypes {
            release {
                isMinifyEnabled = false
                proguardFiles(
                    getDefaultProguardFile("proguard-android-optimize.txt"),
                    "proguard-rules.pro"
                )
            }
        }
        buildTypes {
            debug {
                isMinifyEnabled = false
                buildConfigField("String", "BASE_URL", "\"jetauthapi-kotlin-backend.onrender.com\"")
            }
            release {
                isMinifyEnabled = true
                proguardFiles(
                    getDefaultProguardFile("proguard-android-optimize.txt"),
                    "proguard-rules.pro",
                )
                buildConfigField("String", "BASE_URL", "\"jetauthapi-kotlin-backend.onrender.com\"")
            }
        }
        compileOptions {
            sourceCompatibility = JavaVersion.VERSION_1_8
            targetCompatibility = JavaVersion.VERSION_1_8
        }
        kotlinOptions {
            jvmTarget = "1.8"
        }
        buildFeatures {
            compose = true
            buildConfig = true
        }
        composeOptions {
            kotlinCompilerExtensionVersion = "1.5.14"
        }



    }


    dependencies {

        implementation(libs.androidx.core.splashscreen)
        implementation(libs.androidx.lifecycle.runtime.ktx)
        implementation(libs.androidx.activity.compose)

        // Jetpack Compose
        implementation(platform(libs.androidx.compose.bom))
        implementation(libs.androidx.compose.ui)
        implementation(libs.androidx.compose.ui.graphics)
        implementation(libs.androidx.compose.ui.tooling)
        implementation(libs.androidx.compose.material3)
        implementation(libs.androidx.compose.navigation)

        // Dependency Injection - Hilt
        implementation(libs.hilt)
        implementation(libs.androidx.hilt.compose.navigation)
        debugImplementation(libs.androidx.ui.tooling)
        ksp(libs.hilt.compiler)

        // Networking - Ktor
        implementation(libs.ktor.client.android)
        implementation(libs.ktor.auth)
        implementation(libs.ktor.client.core)
        implementation(libs.ktor.client.logging)
        implementation(libs.ktor.client.content.negotiation)
        implementation(libs.ktor.serialization)

        // Data Storage - Jetpack DataStore and Encrypted Preferences
        implementation(libs.androidx.datastore.preferences)
        implementation(libs.androidx.security.crypto)

        // Testing
        testImplementation(libs.junit)
        androidTestImplementation(libs.androidx.junit)
        androidTestImplementation(libs.androidx.espresso.core)
        androidTestImplementation(platform(libs.androidx.compose.bom))
        androidTestImplementation(libs.androidx.ui.test.junit4)

        // Debugging
        debugImplementation(libs.androidx.compose.ui.tooling)
        debugImplementation(libs.androidx.ui.test.manifest)

        implementation(libs.kotlinx.coroutines.core)
        implementation(libs.kotlinx.coroutines.android)
    }