package analyzer.core

data class ExtensionStat(
    val extension: String,
    val files: Int,
    val lines: Long,
)

data class FileStat(
    val path: String,
    val lines: Long,
)

data class AnalysisResult(
    val byExtension: List<ExtensionStat>,
    val longest: List<FileStat>,
)