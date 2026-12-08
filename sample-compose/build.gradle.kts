import org.gradle.kotlin.dsl.support.kotlinCompilerOptions

// Push mode of the build: automatic (the default), or manual with -PconnectPushMode=manual, in
// which the app's own FirebaseMessagingService (src/pushManual) receives every push and hands
// Connect's pushes and tokens to ConnectFcm, as an app with other push senders does. Manual mode
// needs a Connect SDK with PushMode.MANUAL, and FCM: this app has no HmsMessageService.
val pushMode = providers.gradleProperty("connectPushMode").orNull ?: "automatic"
if (pushMode != "automatic" && pushMode != "manual") {
    throw GradleException("connectPushMode must be automatic or manual, not \"$pushMode\"")
}
val manualPushMode = pushMode == "manual"

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.google.services)
    id("com.huawei.agconnect")
}

android {
    namespace = "com.acoustic.connect.android.demo.connect.external"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.acoustic.connect.android.demo.connect.external"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        buildConfigField("String", "CONNECT_PUSH_MODE", "\"$pushMode\"")

        if (manualPushMode) {
            // Shows the mode in dumpsys package, so a test can tell the two APKs apart.
            versionNameSuffix = "-manual"
            // The app's own FCM service receives pushes in place of the SDK's. Only the flag of
            // the provider whose service the app keeps is set.
            resValue("bool", "connect_fcm_messaging_service_enabled", "false")
        }
    }

    sourceSets.getByName("main") {
        java.srcDir(if (manualPushMode) "src/pushManual/java" else "src/pushAutomatic/java")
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
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.8"
    }
}

androidComponents {
    onVariants { variant ->
        if (manualPushMode) {
            variant.sources.manifests.addStaticManifestFile("src/pushManual/AndroidManifest.xml")
        }
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.viewModelCompose)
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.navigation.compose)
    implementation(libs.compose.material.icons.core)
    implementation(libs.compose.material.icons.extended)

    implementation(project(":shared"))
    implementation(libs.connect.push)

    implementation(platform(libs.firebase.bom))
    implementation(libs.firebase.messaging)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}