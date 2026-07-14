import org.jetbrains.changelog.Changelog
import org.jetbrains.changelog.markdownToHTML
import org.jetbrains.intellij.platform.gradle.TestFrameworkType

plugins {
    id("org.jetbrains.kotlin.jvm") version "2.4.10"
    id("org.jetbrains.intellij.platform") version "2.5.0"
    id("org.jetbrains.changelog") version "2.5.0"
}



repositories {
    mavenCentral()
    intellijPlatform {
        defaultRepositories()
    }
}

dependencies {
    testImplementation("junit:junit:4.13.2")

    intellijPlatform {
        intellijIdeaCommunity("2024.3.7", useInstaller = false)
        bundledPlugin("org.jetbrains.plugins.textmate")
        bundledPlugin("com.intellij.java")
        testFramework(TestFrameworkType.Platform)
        javaCompiler()
    }
}

// ... rest of your config stays the same