plugins {
    id("com.android.library")
}

android {
    namespace = "com.akshare.android"
    compileSdk = 34

    defaultConfig {
        minSdk = 21

        consumerProguardFiles("consumer-rules.pro")
    }

    compileOptions {
        isCoreLibraryDesugaringEnabled = true
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
}

dependencies {
    // Java 8+ desugaring for java.time on older Android versions
    coreLibraryDesugaring("com.android.tools:desugar_jdk_libs:2.0.4")

    // HTTP Client (Android compatible)
    implementation("com.squareup.okhttp3:okhttp:4.12.0")

    // HTML Parser
    implementation("org.jsoup:jsoup:1.17.2")

    // JSON Processing
    implementation("com.fasterxml.jackson.core:jackson-databind:2.16.0")
    implementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310:2.16.0")

    // Cache (api because CacheManager.getStats() exposes Caffeine types)
    api("com.github.ben-manes.caffeine:caffeine:2.9.3")

    // SLF4J API (consumer adds binding, e.g. slf4j-android or slf4j-timber)
    compileOnly("org.slf4j:slf4j-api:1.7.36")
}
