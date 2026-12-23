plugins {
    id("com.refinedmods.refinedarchitect.common")
}

repositories {
    maven {
        name = "Refined Storage"
        url = uri("https://maven.creeperhost.net")
        content {
            includeGroup("com.refinedmods.refinedstorage")
        }
    }
}

val modVersion = providers.gradleProperty("modVersion").get()

refinedarchitect {
    version = modVersion
    common()
    testing()
    publishing {
        maven = true
    }
}

base {
    archivesName.set("refinedfluidsubstitution-common")
}

val refinedstorageVersion = providers.gradleProperty("refinedstorageVersion").get()

dependencies {
    api("com.refinedmods.refinedstorage:refinedstorage-common:${refinedstorageVersion}")

    testImplementation(libs.junit.api)
    testImplementation(libs.junit.params)
    testImplementation(libs.assertj)
    testRuntimeOnly(libs.junit.engine)
}
