hubdle {
    config {
        analysis()
        binaryCompatibilityValidator()
        documentation {
            api()
        }
        explicitApi()
        publishing()
    }

    kotlin {
        jvm {
            main {
                dependencies {
                    api(gradleKotlinDsl())
                    api(hubdle.javiersc.kotlin.stdlib)
                    api(projects.gradleTestExtensionsSubprojects.gradleCommonTestExtensions)
                    api(projects.gradleTestExtensionsSubprojects.gradleProjectTestExtensions)
                    api(projects.gradleTestExtensionsSubprojects.gradleTestkitTestExtensions)
                }
            }
        }
    }

    gradle { //
        testKit()
    }
}
