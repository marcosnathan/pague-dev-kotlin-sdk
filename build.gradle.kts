allprojects {
    repositories {
        mavenCentral()
        gradlePluginPortal()
    }
    group = "com.github.marcosnathan"
    version = providers.gradleProperty("libVersion").getOrElse("dev")
}