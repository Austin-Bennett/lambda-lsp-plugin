pluginManagement {
    repositories {
        maven("https://plugins.gradle.org/m2/")
        maven("https://www.jetbrains.com/intellij-sdk/docs")
        mavenCentral()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}


rootProject.name = "lambda-lsp-plugin"
