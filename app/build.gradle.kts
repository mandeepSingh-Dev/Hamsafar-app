plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.jetbrains.kotlin.serialization)
    alias(libs.plugins.ksp)
    id("kotlin-parcelize")
    id("com.google.dagger.hilt.android")
}

android {
    namespace = "com.app.hmsfr"
    compileSdk {
        version = release(37)
    }

    signingConfigs {
//        getByName("debug") {
//            storePassword = "12345678"
//        }
        create("dev-release") {
            storeFile = file("/Users/mandeepsingh/Downloads/Hmsfr/app/src/main/hamsafar_dev_releaseKey_2.jks")
            storePassword = "12345678"
            keyAlias = "key0"
            keyPassword = "12345678"
        }
    }


    defaultConfig {
        applicationId = "com.app.hmsfr"
        minSdk = 28
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }

        create("dev-release") {
            initWith(getByName("release"))

            isShrinkResources = true
            isMinifyEnabled = true


            // Use the release variant from library modules
            matchingFallbacks += listOf("release")

            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "src/main/keepRules/rules.keep"
            )

            signingConfig = signingConfigs.getByName("dev-release")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
        isCoreLibraryDesugaringEnabled = true
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)

    implementation(project(":core-common"))
    implementation(project(":core-navigation"))
    implementation(project(":core-network"))
    implementation(project(":core-ui"))
    implementation(project(":feature-splash"))
    implementation(project(":feature-auth"))
    implementation(project(":feature-home"))
    implementation(project(":feature-chat"))
    implementation(project(":core-auth"))
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)



    //Navigation 3
    implementation(libs.androidx.navigation3.ui)
    implementation(libs.androidx.navigation3.runtime)
    implementation(libs.androidx.lifecycle.viewmodel.navigation3)
    implementation(libs.androidx.material3.adaptive.navigation3)
    implementation(libs.kotlinx.serialization.core)


    //DAGGER-HILT
    implementation(libs.hilt.android)
    debugImplementation(libs.leakcanary)
    ksp(libs.hilt.compiler)

    //Coil
    implementation(libs.coil.compose)
//    implementation(libs.coil.network.okhttp)

    //Socket
    implementation("io.socket:socket.io-client:2.1.2")


//AWS S3
    implementation(libs.aws.android.sdk.s3) // Use the latest version
    implementation(libs.core)

    //Retrofit
    implementation(libs.retrofit)
    //noinspection UseTomlInstead
    implementation("com.squareup.retrofit2:converter-gson:3.0.0")
    //Okhttp Logging Interceptor
    implementation(libs.logging.interceptor)


//Datastore
    implementation(libs.androidx.datastore.preferences)

    //GSON
    implementation("com.google.code.gson:gson:2.14.0")

    //Constraint-Layout
    implementation(libs.androidx.constraintlayout.compose)

    implementation(libs.material3)
    implementation(libs.material.icons.core)
    coreLibraryDesugaring(libs.desugar.jdk.libs)

    implementation(libs.androidx.hilt.navigation.compose)


    implementation(libs.firebase.messaging)

}