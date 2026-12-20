package com.javiersc.gradle.plugin.extensions

import org.gradle.api.Project
import org.gradle.api.artifacts.Configuration
import org.gradle.api.artifacts.ProjectDependency
import org.gradle.kotlin.dsl.withType
import org.gradle.plugin.devel.tasks.PluginUnderTestMetadata

/**
 * Adds the [projects] to the classpath of the plugin under test, which the Gradle TestKit
 * `withPluginClasspath()` uses, so the functional tests can apply the plugins of other projects.
 *
 * TODO: Temporary, remove it when the Gradle TestKit plugin
 *   (https://github.com/autonomousapps/dependency-analysis-gradle-plugin/tree/main/testkit) doesn't
 *   create a cycle between the `installForFunctionalTest` tasks of a project and the projects its
 *   functional tests depend on. Then the functional tests can depend on them with
 *   `functionalTestImplementation`, and get their plugins from the functional test repository.
 */
public fun Project.pluginUnderTestClasspath(vararg projects: ProjectDependency) {
    val classpath: Configuration = pluginUnderTestClasspathConfiguration()
    for (project: ProjectDependency in projects) {
        dependencies.add(classpath.name, project)
    }
}

private fun Project.pluginUnderTestClasspathConfiguration(): Configuration =
    configurations.findByName(PLUGIN_UNDER_TEST_CLASSPATH)
        ?: configurations.create(PLUGIN_UNDER_TEST_CLASSPATH).also { classpath: Configuration ->
            classpath.isCanBeConsumed = false
            tasks.withType<PluginUnderTestMetadata>().configureEach {
                metadata: PluginUnderTestMetadata ->
                metadata.pluginClasspath.from(classpath)
            }
        }

private const val PLUGIN_UNDER_TEST_CLASSPATH: String = "pluginUnderTestClasspath"
