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

                    implementation(hubdle.javiersc.semver.core)
                }
            }
        }
    }

    gradle { //
        testKit()
    }
}
