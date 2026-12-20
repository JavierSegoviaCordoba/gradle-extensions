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
                }
            }
        }
    }

    gradle { //
        testKit()
    }
}
