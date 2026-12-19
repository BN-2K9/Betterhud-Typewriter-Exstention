plugins {
    kotlin("jvm") version "2.3.0"
    id("com.typewritermc.module-plugin") version "2.1.0"
}

group = "com.bn2k9"
version = "0.1"

typewriter {
    namespace = "bn2k9"

    extension {
        name = "BetterHud"
        shortDescription = "Add BetterHud support to Typewriter"
        description = "Very long and cool description that no one is ever gonna read. So why would i need to write it! And yet it isn't long enough...."
        engineVersion = "0.9.0-beta-177"
        channel = com.typewritermc.moduleplugin.ReleaseChannel.BETA

        paper {
            // Optional - If you want to make sure a plugin is required to be installed to use this extension
            dependency("Betterhud")
        }
    }
}

dependencies {
    compileOnly(libs.betterhud.api)
}

repositories {
    mavenCentral()
}

kotlin {
    jvmToolchain(25)
}

tasks.test {
    useJUnitPlatform()
}