import com.javiersc.gradle.properties.extensions.getStringProperty

plugins {
    id("fake.plugin")
}

println("gradle.local.prop.string: ${getStringProperty("gradle.local.prop.string").orNull}")
println("local.prop.string: ${getStringProperty("local.prop.string").orNull}")
