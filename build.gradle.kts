import me.modmuss50.mpp.PublishModTask

plugins {
    id("com.refinedmods.refinedarchitect.root")
    id("com.refinedmods.refinedarchitect.base")
    id("me.modmuss50.mod-publish-plugin") version "2.2.1"
}

val modVersion = providers.gradleProperty("modVersion").get()
val currentChangelog = providers.gradleProperty("currentChangelog").get()
val minecraftVersion = providers.gradleProperty("minecraftVersion").get()

version = modVersion

val runRequiredTests = tasks.register("runRequiredTests") {
    group = LifecycleBasePlugin.VERIFICATION_GROUP
    description = "Runs tests required before building or publishing."

    dependsOn(":common:test")
}

tasks.withType<PublishModTask>().configureEach {
    dependsOn(runRequiredTests)
}

tasks.named("build") {
    dependsOn(runRequiredTests)
}

publishMods {
    version = modVersion
    changelog = currentChangelog
    type = STABLE

    val cfOptions = curseforgeOptions {
        accessToken = providers.environmentVariable("CURSEFORGE_TOKEN")
        projectId = "1654826"
        minecraftVersions.add(minecraftVersion)
        client = true
        server = true
    }

    val mrOptions = modrinthOptions {
        accessToken = providers.environmentVariable("MODRINTH_TOKEN")
        projectId = "d0GLcSU4"
        displayName = "Refined Fluid Substitution $modVersion"
        minecraftVersions.add(minecraftVersion)
    }

    curseforge("curseforgeFabric") {
        from(cfOptions)
        file(project(":fabric"))
        modLoaders.add("fabric")
        displayName = file.map { it.asFile.name }
        requires("refined-storage", "fabric-api")
    }

    curseforge("curseforgeNeoforge") {
        from(cfOptions)
        file(project(":neoforge"))
        modLoaders.add("neoforge")
        displayName = file.map { it.asFile.name }
        requires("refined-storage")
    }

    modrinth("modrinthFabric") {
        from(mrOptions)
        file(project(":fabric"))
        modLoaders.add("fabric")
        requires("refined-storage", "fabric-api")
    }

    modrinth("modrinthNeoforge") {
        from(mrOptions)
        file(project(":neoforge"))
        modLoaders.add("neoforge")
        requires("refined-storage")
    }
}

subprojects {
    group = "com.ultramega.refinedfluidsubstitution"
}