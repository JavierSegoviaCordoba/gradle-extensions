package com.javiersc.integration.tests

import com.javiersc.gradle.project.test.extensions.GradleProjectTest
import io.kotest.matchers.shouldBe
import java.io.File
import kotlin.test.Test

internal class GradleProjectTestExtensionsTest : GradleProjectTest() {

    @Test
    fun `GIVEN a null sandbox path WHEN project builds THEN project's name is an empty string`() {
        gradleProjectTest(sandboxPath = null) { name.shouldBe("") }
    }

    @Test
    fun `GIVEN a sandbox path WHEN project builds THEN project's name is 'fake-file'`() {
        gradleProjectTest(sandboxPath = "fake-file") { name.shouldBe("fake-file") }
    }

    @Test
    fun `GIVEN an afterEvaluate action WHEN project evaluates THEN the action runs`() {
        gradleProjectTest(name = "sandbox-project") {
            var isEvaluated = false
            afterEvaluate { _ -> isEvaluated = true }

            isEvaluated.shouldBe(false)

            project.evaluate()

            isEvaluated.shouldBe(true)
        }
    }

    @Test
    fun `GIVEN no Gradle user home WHEN project builds THEN it is inside the build directory`() {
        gradleProjectTest(name = "sandbox-project") {
            val expectedGradleUserHomeDir: File =
                File("build/project-builder/gradle-user-home").canonicalFile

            gradle.gradleUserHomeDir.canonicalFile.shouldBe(expectedGradleUserHomeDir)
        }
    }
}
