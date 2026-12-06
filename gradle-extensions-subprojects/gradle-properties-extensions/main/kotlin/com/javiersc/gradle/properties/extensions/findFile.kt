package com.javiersc.gradle.properties.extensions

import java.io.File
import org.gradle.api.Project
import org.gradle.api.initialization.Settings

internal fun findFileRecursivelyInProjects(fileName: String, project: Project): File? {
    val rootDir: File = project.isolated.rootProject.projectDirectory.asFile
    val projectDir: File = project.layout.projectDirectory.asFile
    return generateSequence(projectDir) { dir: File -> dir.parentFile.takeIf { dir != rootDir } }
        .map { dir: File -> dir.resolve(fileName) }
        .firstOrNull(File::exists)
}

internal fun findFileRecursivelyInSettings(fileName: String, settings: Settings): File? {
    val settingsLocalProps: File = settings.settingsDir.resolve(fileName)
    if (settingsLocalProps.exists()) return settingsLocalProps

    val rootProjectLocalProps: File = settings.rootDir.resolve(fileName)
    if (rootProjectLocalProps.exists()) return rootProjectLocalProps

    return null
}
