package analyzer.cli

import analyzer.core.RepoAnalyzer
import analyzer.core.format
import java.io.File
import kotlin.system.exitProcess

fun main(args: Array<String>) {
    if (args.size != 1) {
        System.err.println("Usage: repo-analyzer <directory>")
        exitProcess(2)
    }

    val root = File(args[0])
    if (!root.isDirectory) {
        System.err.println("Not a directory: ${args[0]}")
        exitProcess(1)
    }

    val text = format(RepoAnalyzer.analyze(root))
    if (text.isNotEmpty()) {
        println(text)
    }
}