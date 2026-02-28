import com.github.marcosnathan.PublishingDataExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.publish.PublishingExtension
import org.gradle.api.publish.maven.MavenPublication
import org.gradle.internal.Actions.with
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.create
import org.gradle.kotlin.dsl.get

class MavenPublishConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            apply(plugin = "maven-publish")
            val libraryData = extensions.create<PublishingDataExtension>("libraryData")

            extensions.configure<PublishingExtension> {
                publications {
                    create<MavenPublication>("mavenJava"){
                        groupId = group.toString()
                        artifactId = artifactId
                        version = version.toString()
                        from(components["java"])
                        pom {
                            description.set(libraryData.description)
                        }
                    }
                }
            }
        }
    }

}