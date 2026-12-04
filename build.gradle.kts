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
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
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
