package app.luxion.nexus.navigation.sections

import app.luxion.nexus.documentTitle
import app.luxion.nexus.i18n.Language
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals
import kotlin.test.assertTrue

class PositioningCopyTest {

    private val retiredTitles = listOf("Architect", "Arquitecto", "Senior Developer", "Desarrollador Senior", "Product engineer", "Ingeniero de producto")

    private val freelance = entries.single { it.company == "Freelance" && it.end == null }

    @Test
    fun heroStatesTheHeadlineInEnglish() {
        val english = HeroAboutSection.content.getValue(Language.English)
        assertEquals("Mobile Tech Lead", english.role)
        assertEquals("I build with AI agents in parallel and teach my team to do the same, from spec to real device.", english.intro)
    }

    @Test
    fun heroStatesTheHeadlineInSpanish() {
        val spanish = HeroAboutSection.content.getValue(Language.Spanish)
        assertEquals("Mobile Tech Lead", spanish.role)
        assertEquals("Desarrollo con agentes de IA en paralelo, y enseño a mi equipo a hacerlo, de la spec al dispositivo real.", spanish.intro)
    }

    @Test
    fun documentTitleUsesTheTechLeadTitle() {
        assertEquals("Ciro Feliu · Mobile Tech Lead", documentTitle(Language.English))
        assertEquals("Ciro Feliu · Mobile Tech Lead", documentTitle(Language.Spanish))
    }

    @Test
    fun freelanceRoleStaysInEnglishWithTranslatedDescriptions() {
        val english = freelance.content.getValue(Language.English)
        val spanish = freelance.content.getValue(Language.Spanish)
        assertEquals("Contract engineer for AI-first product teams", english.role)
        assertEquals(english.role, spanish.role)
        assertNotEquals(english.description, spanish.description)
    }

    @Test
    fun noRetiredTitleRemainsInHeroCurrentExperienceOrDocumentTitle() {
        val strings = Language.entries.flatMap { language ->
            val hero = HeroAboutSection.content.getValue(language)
            listOf(hero.role, hero.intro, hero.bio, documentTitle(language)) +
                entries.filter { it.end == null }.flatMap { entry -> entry.content.getValue(language).let { listOf(it.role, it.description) } }
        }
        val offending = strings.filter { text -> retiredTitles.any { it in text } }
        assertTrue(offending.isEmpty(), "Retired titles still present: $offending")
    }
}
