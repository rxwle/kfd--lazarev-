package analyzer.core

import java.io.File
import java.nio.file.Files

object RepoAnalyzer {
    private val allowedExtensions = setOf("kt", "kts", "md")
    private val skippedDirs = setOf(".git", ".gradle", "build")

    fun analyze(root: File): AnalysisResult {
        require(root.isDirectory) { "Not a directory: ${root.path}" }

        val rows = root.walkTopDown()
            .onEnter { dir ->
                dir == root ||
                        (dir.name !in skippedDirs && !Files.isSymbolicLink(dir.toPath()))
            }
            .filter { file ->
                file.isFile &&
                        file.extension in allowedExtensions &&
                        !Files.isSymbolicLink(file.toPath())
            }
            .map { file ->
                val relativePath = file.relativeTo(root).invariantSeparatorsPath
                val lines = file.useLines { it.count().toLong() }
                Row(relativePath, file.extension, lines)
            }
            .toList()

        val byExtension = rows
            .groupBy { it.extension }
            .map { (ext, group) ->
                ExtensionStat(
                    extension = ext,
                    files = group.size,
                    lines = group.map { it.lines }.sum(),
                )
            }
            .sortedBy { it.extension }

        val longest = rows
            .sortedWith(
                compareByDescending<Row> { it.lines }
                    .thenBy { it.relativePath },
            )
            .take(3)
            .map { FileStat(it.relativePath, it.lines) }

        return AnalysisResult(byExtension, longest)
    }

    private data class Row(
        val relativePath: String,
        val extension: String,
        val lines: Long,
    )
}