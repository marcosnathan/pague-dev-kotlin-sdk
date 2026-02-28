plugins {
    alias(libs.plugins.pague.dev.jvm.library)
    alias(libs.plugins.kotlin.plugin.serialization)
}

dependencies {
    api(libs.ktor.client.core)
    api(libs.ktor.client.cio)
    api(libs.ktor.client.serialization)
    api(libs.ktor.client.logging)
    api(libs.ktor.client.content.negotiation)

    testImplementation(libs.ktor.client.mock)
}
