package app.luxion.nexus.navigation.sections

import app.luxion.nexus.i18n.Language
import java.io.File
import kotlin.test.Test
import kotlin.test.assertTrue

class NoscriptBioTest {

    private val indexHtml = File("../webApp/src/webMain/resources/index.html")

    private fun String.collapseWhitespace() = replace(Regex("\\s+"), " ")

    @Test
    fun noscriptFallbackRepeatsTheEnglishBio() {
        val noscript = indexHtml.readText().substringAfter("<noscript>").substringBefore("</noscript>").collapseWhitespace()
        val bio = HeroAboutSection.content.getValue(Language.English).bio.collapseWhitespace()
        assertTrue(bio in noscript, "The noscript fallback in index.html no longer matches the English bio")
    }
}
