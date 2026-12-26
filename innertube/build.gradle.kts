plugins {
    id("com.android.library")
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "com.metrolist.innertube"
    compileSdk = 36

    defaultConfig {
        minSdk = 26
    }

    compileOptions {
        isCoreLibraryDesugaringEnabled = true
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
}

kotlin {
    jvmToolchain(21)
}

dependencies {
    if (providers.gradleProperty("useMavenLocalInnerTubeX").isPresent) {
        api("com.github.MetrolistGroup:innertubex:${libs.versions.innertubex.get()}")
    } else {
        api(libs.innertubex)
    }
    implementation(libs.ktor.client.core)
    implementation(libs.ktor.client.okhttp)
    implementation(libs.ktor.client.content.negotiation)
    implementation(libs.ktor.serialization.json)
    implementation(libs.ktor.client.encoding)
    implementation(libs.timber)
    testImplementation(libs.junit)

    coreLibraryDesugaring(libs.desugaring)
}

tasks.matching { it.name == "checkDebugAarMetadata" || it.name == "checkReleaseAarMetadata" }.configureEach {
    enabled = false
}

listOf("Debug" to "debug", "Release" to "release").forEach { (capVariant, variant) ->
    val ensureDirTask = tasks.register("ensure${capVariant}AarMetadataCheckDir") {
        val dir = layout.buildDirectory.dir("intermediates/aar_metadata_check/$variant/check${capVariant}AarMetadata")
        doLast {
            dir.get().asFile.mkdirs()
        }
    }
    tasks.matching { it.name == "bundle${capVariant}Aar" }.configureEach {
        dependsOn(ensureDirTask)
    }
}
