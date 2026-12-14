plugins {
    id("com.android.library")
    id("org.jetbrains.kotlin.android")
}

// Native side of rustcanvas's plugin channel: the `RustCanvasPlugin` interface, `RustCanvasPluginHost` and the native halves
// of the built-in plugins. No app logic. Copied into a project as `android/rustcanvas-plugin-kit`.
android {
    namespace = "io.github.trmquang93.rustcanvas.plugin"
    compileSdk = 36
    defaultConfig { minSdk = 24 }
    testOptions { unitTests.isReturnDefaultValues = true }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
}

dependencies {
    // LifecycleOwner: LifecyclePlugin asks whether the activity is already resumed when it starts.
    implementation("androidx.lifecycle:lifecycle-common:2.9.4")
    testImplementation("junit:junit:4.13.2")
    testImplementation("org.mockito:mockito-core:5.14.2")
    testImplementation("org.json:json:20240303")
    testImplementation("androidx.lifecycle:lifecycle-runtime:2.9.4")
}

// ---- appended by scripts/mirror-kits.sh (not in the monorepo's kit folder): publishing for JitPack / mavenLocal ----------
apply(plugin = "maven-publish")
group = "com.github.trmquang93"
version = (findProperty("kitVersion") as String?) ?: System.getenv("VERSION") ?: "0.0.0-SNAPSHOT"
android { publishing { singleVariant("release") { withSourcesJar() } } }
afterEvaluate {
    extensions.configure<PublishingExtension>("publishing") {
        publications {
            register<MavenPublication>("release") {
                from(components["release"])
                groupId = "com.github.trmquang93"
                artifactId = "RustCanvasPluginKit-Android"
                version = project.version.toString()
            }
        }
    }
}

// ---- appended by scripts/mirror-kits.sh: the licence in the published pom ----------------------------------------------------
afterEvaluate {
    extensions.configure<PublishingExtension>("publishing") {
        publications.withType<MavenPublication>().configureEach {
            pom {
                name.set("RustCanvasPluginKit-Android")
                description.set("Native (Kotlin) side of RustCanvas's plugin channel.")
                url.set("https://github.com/trmquang93/rustcanvas")
                licenses {
                    license { name.set("MIT License"); url.set("https://opensource.org/licenses/MIT") }
                    license { name.set("Apache License, Version 2.0"); url.set("https://www.apache.org/licenses/LICENSE-2.0.txt") }
                }
                developers { developer { name.set("Quang Tran") } }
                scm { url.set("https://github.com/trmquang93/rustcanvas") }
            }
        }
    }
}
