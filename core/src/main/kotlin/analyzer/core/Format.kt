package analyzer.core

fun format(result: AnalysisResult): String = buildString {
    result.byExtension.forEach { stat ->
        appendLine(
            "${stat.extension}: ${stat.files} ${plural(stat.files, "file", "files")}, " +
                    "${stat.lines} ${plural(stat.lines, "line", "lines")}",
        )
    }
    if (result.longest.isNotEmpty()) {
        appendLine("Longest files:")
        result.longest.forEach { file ->
            appendLine("${file.path} (${file.lines})")
        }
    }
}.trimEnd()

private fun plural(n: Number, one: String, many: String): String =
    if (n.toLong() == 1L) one else many