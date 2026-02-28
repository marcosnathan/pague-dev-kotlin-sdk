import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    `kotlin-dsl`
}

group = "com.github.marcosnathan.paguedev.buildSrc"

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_17
    }
}

dependencies {
    implementation(libs.kotlin.gradle.plugin)
    implementation(libs.dokka.gradle.plugin)
}

tasks {
    validatePlugins {
        enableStricterValidation = true
        failOnWarning = true
    }
}

gradlePlugin {
    plugins {
        register("dokka") {
            id = libs.plugins.pague.dev.dokka.get().pluginId
            implementationClass = "JvmDokkaConventionPlugin"
        }
        register("jvmLibrary") {
            id = libs.plugins.pague.dev.jvm.library.get().pluginId
            implementationClass = "JvmLibraryConventionPlugin"
        }
        register("mavenPublish") {
            id = libs.plugins.pague.dev.maven.publish.get().pluginId
            implementationClass = "MavenPublishConventionPlugin"
        }
    }
}
