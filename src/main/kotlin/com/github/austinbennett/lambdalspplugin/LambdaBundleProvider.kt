package com.github.austinbennett.lambdalspplugin

import okio.Path.Companion.toPath
import org.jetbrains.plugins.textmate.api.TextMateBundleProvider
import java.nio.file.Files
import java.nio.file.Paths
import kotlin.io.path.Path
import kotlin.io.path.createDirectories

class LambdaBundleProvider : TextMateBundleProvider {
    override fun getBundles(): List<TextMateBundleProvider.PluginBundle> {
        val bundleDir = Files.createTempDirectory("lambda-textmate")
        val files = listOf(
            "package.json",
            "syntaxes/lambda.tmLanguage.json"
        )

        for (file in files) {
            val stream = LambdaBundleProvider::class.java.classLoader
                .getResourceAsStream("textmate/lambda/$file") ?: continue
            val target = bundleDir.resolve(file)
            Files.createDirectories(target.parent)
            Files.copy(stream, target)
        }

        return listOf(TextMateBundleProvider.PluginBundle("lm", bundleDir))
    }
}