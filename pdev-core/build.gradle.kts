plugins {
    alias(libs.plugins.pague.dev.jvm.library)
    alias(libs.plugins.kotlin.plugin.serialization)
    alias(libs.plugins.pague.dev.maven.publish)
    alias(libs.plugins.pague.dev.dokka)
}

dependencies {
    api(libs.ktor.client.core)
    api(libs.ktor.client.cio)
    api(libs.ktor.client.serialization)
    api(libs.ktor.client.logging)
    api(libs.ktor.client.content.negotiation)


    testImplementation(libs.ktor.client.mock)
}


libraryData {
    name = "Pague.dev Kotlin SDK"
    description = "Kotlin SDK for integrating with the Pague.dev API."
    artifactId = "pague-dev-kotlin-sdk-core"
}