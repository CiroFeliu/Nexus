package app.luxion.nexus.blog

import java.nio.file.Files
import java.nio.file.Path
import kotlin.io.path.isRegularFile
import kotlin.io.path.name
import kotlin.io.path.readText
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class AnalyticsTest {

    private val token = "placeholderToken"
    private val fixtures = Path.of(AnalyticsTest::class.java.getResource("/fixtures")!!.toURI())

    private fun generatedPages(analyticsToken: String?): Map<String, String> {
        val output = tempDir()
        generateBlog(
            BlogConfig(
                postsDir = fixtures.resolve("posts"),
                fontsDir = fixtures.resolve("fonts"),
                outputDir = output,
                includeDrafts = true,
                analyticsToken = analyticsToken,
            ),
        )
        val blog = output.resolve("blog")
        return Files.walk(blog).use { paths ->
            paths.filter { it.isRegularFile() && it.name == "index.html" }.toList()
                .associate { blog.relativize(it).toString() to it.readText() }
        }
    }

    @Test
    fun everyPageLoadsTheBeaconBeforeTheEndOfBodyWhenGivenAToken() {
        val pages = generatedPages(token)

        assertEquals(
            setOf(
                "index.html",
                "hello-multiplatform/index.html",
                "hola-multiplataforma/index.html",
                "unfinished-notes/index.html",
            ),
            pages.keys,
        )
        pages.forEach { (path, html) ->
            assertTrue("${analyticsSnippet(token)}\n</body>" in html, path)
            assertEquals(1, Regex("beacon\\.min\\.js").findAll(html).count(), path)
        }
    }

    @Test
    fun noPageReferencesTheBeaconWithoutAToken() {
        generatedPages(null).forEach { (path, html) ->
            assertFalse("cloudflareinsights.com" in html, path)
        }
    }

    @Test
    fun snippetIsCloudflaresDeferredBeaconWithTheToken() {
        assertEquals(
            "<script defer src=\"https://static.cloudflareinsights.com/beacon.min.js\" " +
                "data-cf-beacon='{\"token\": \"$token\"}'></script>",
            analyticsSnippet(token),
        )
    }

    @Test
    fun blankOrMissingTokenMeansNoAnalytics() {
        assertNull(parseAnalyticsToken(null))
        assertNull(parseAnalyticsToken(""))
        assertNull(parseAnalyticsToken("  \n"))
    }

    @Test
    fun tokenIsTrimmed() {
        assertEquals(token, parseAnalyticsToken(" $token\n"))
    }

    @Test
    fun pagesValidateTheTokenThemselves() {
        val catalog = BlogCatalog.of(emptyList(), includeDrafts = false)

        assertFalse("cloudflareinsights.com" in BlogPages(catalog, "https://cirofeliu.es", "  ").listPage())
        assertFailsWith<IllegalArgumentException> { BlogPages(catalog, "https://cirofeliu.es", "x' onload='y") }
    }

    @Test
    fun webAppBuildEmitsTheSameSnippetAndTokenRule() {
        val buildScript = Path.of(System.getProperty("nexus.repoRoot"), "webApp", "build.gradle.kts").readText()
        val kotlinLiteral = { text: String -> text.replace("\"", "\\\"") }
        val (opening, attribute) = analyticsSnippet("\$token").split("\" ", limit = 2).let { "${it[0]}\" " to it[1] }

        assertTrue("\"${kotlinLiteral(opening)}\" +" in buildScript, buildScript)
        assertTrue("\"${kotlinLiteral(attribute)}\"" in buildScript, buildScript)
        assertTrue("Regex(\"[A-Za-z0-9]+\")" in buildScript, buildScript)
    }

    @Test
    fun malformedTokenIsRejectedNamingTheVariable() {
        listOf("abc\"def", "abc' onload='x", "abc def", "abc<", "tökén").forEach { raw ->
            val exception = assertFailsWith<IllegalArgumentException>(raw) { parseAnalyticsToken(raw) }
            assertTrue(ANALYTICS_TOKEN_VARIABLE in exception.message.orEmpty(), raw)
        }
    }
}
