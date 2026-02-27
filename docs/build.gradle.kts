plugins {
    alias(libs.plugins.pague.dev.dokka)
}

dependencies {
    rootProject.subprojects.filter { it.name !in listOf("docs") }.forEach {
        println(it.name)
        dokka(project(":${it.name}"))
    }
}