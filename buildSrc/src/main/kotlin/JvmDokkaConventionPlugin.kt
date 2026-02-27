import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.internal.Actions.with
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.named
import org.jetbrains.dokka.gradle.DokkaExtension
import org.jetbrains.dokka.gradle.engine.plugins.DokkaHtmlPluginParameters

class JvmDokkaConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            apply(plugin = "org.jetbrains.dokka")
            configure<DokkaExtension> {
                moduleName.set(if (project.name != "docs") project.name else "Pague.dev Kotlin SDK")
                dokkaSourceSets.configureEach {
                    sourceRoots.from(project.projectDir.resolve("src/$name/kotlin"))
                    sourceLink {
                        localDirectory.set(file("src/$name/kotlin"))
                        remoteLineSuffix.set("#L")
                        remoteUrl.set(uri("https://github.com/marcosnathan/pague-dev-kotlin-sdk"))
                    }
                }
                pluginsConfiguration.named<DokkaHtmlPluginParameters>("html") {
                    footerMessage.set("Pague.dev Kotlin SDK")

                }
            }
        }
    }
}