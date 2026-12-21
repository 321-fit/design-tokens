plugins {
    id("com.android.library")
    id("org.jetbrains.kotlin.plugin.compose")
}

// Group + artifact name for composite-build substitution.
// Consumers reference this module as `implementation("com.fit321:fitui")`
// — the path is rewired locally via `dependencySubstitution` in the
// consumer `settings.gradle.kts`.
group = "com.fit321"
version = "0.1.0-SNAPSHOT"

base {
    archivesName.set("fitui")
}

android {
    namespace = "com.fit321.designtokens"
    compileSdk {
        version = release(37) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        minSdk = 24
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        compose = true
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    // Same BOM as the app: a component compiled against another Compose than the one it runs
    // with calls methods whose signatures moved (ModalBottomSheet in material3 1.5).
    implementation(platform("androidx.compose:compose-bom:2026.12.00"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-text-google-fonts")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended:1.7.6")
    implementation("androidx.compose.animation:animation")
    // Avatars take a URL, mirroring SwiftUI's AsyncImage in FitAvatar. Coil reads the
    // consumer app's ImageLoader, so a host that registers extra decoders keeps them.
    implementation("io.coil-kt:coil-compose:2.7.0")
}
