package analyzer.core

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.io.TempDir
import java.nio.file.Path
import kotlin.io.path.createDirectories
import kotlin.io.path.writeText

class RepoAnalyzerTest {

    @TempDir
    lateinit var temp: Path

    private fun write(relative: String, content: String) {
        val file = temp.resolve(relative)
        file.parent?.createDirectories()
        file.writeText(content)
    }

    @Test
    fun `reports extensions and longest files`() {
        write("src/A.kt", "package sample\nclass A")
        write("src/B.kt", "package sample\nclass B\n")
        write("README.md", "")
        write("notes.txt", "ignored")

        val result = RepoAnalyzer.analyze(temp.toFile())

        assertEquals(
            listOf(
                ExtensionStat("kt", 2, 4),
                ExtensionStat("md", 1, 0),
            ),
            result.byExtension,
        )
        assertEquals(
            listOf(
                FileStat("src/A.kt", 2),
                FileStat("src/B.kt", 2),
                FileStat("README.md", 0),
            ),
            result.longest,
        )
    }

    @Test
    fun `empty directory gives empty reports`() {
        val result = RepoAnalyzer.analyze(temp.toFile())
        assertEquals(emptyList<ExtensionStat>(), result.byExtension)
        assertEquals(emptyList<FileStat>(), result.longest)
    }

    @Test
    fun `missing path is rejected`() {
        assertThrows<IllegalArgumentException> {
            RepoAnalyzer.analyze(temp.resolve("missing").toFile())
        }
    }

    @Test
    fun `text without trailing newline is one line`() {
        write("A.kt", "abc")
        val result = RepoAnalyzer.analyze(temp.toFile())
        assertEquals(listOf(ExtensionStat("kt", 1, 1)), result.byExtension)
    }
}