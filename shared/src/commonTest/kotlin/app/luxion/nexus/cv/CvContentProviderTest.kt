package app.luxion.nexus.cv

import app.luxion.nexus.i18n.Language
import app.luxion.nexus.navigation.sections.ContactSection
import app.luxion.nexus.navigation.sections.ExperienceSection
import app.luxion.nexus.navigation.sections.HeroAboutSection
import app.luxion.nexus.navigation.sections.ProjectsSection
import app.luxion.nexus.navigation.sections.entries
import app.luxion.nexus.navigation.sections.skillCategories
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotEquals
import kotlin.test.assertTrue

class CvContentProviderTest {

    @Test
    fun buildsHeroFieldsFromHeroAboutSection() {
        val hero = HeroAboutSection.content.getValue(Language.English)

        val content = buildCvContent(Language.English)

        assertEquals(hero.name, content.name)
        assertEquals(hero.role, content.role)
        assertEquals(hero.bio, content.bio)
    }

    @Test
    fun includesEverySkillCategoryExperienceProjectAndContactLink() {
        val content = buildCvContent(Language.English)

        assertEquals(skillCategories.size, content.skillCategories.size)
        assertEquals(entries.size, content.experience.size)
        assertEquals(ProjectsSection.projects.size, content.projects.size)
        assertEquals(ContactSection.links.size, content.contactLinks.size)
    }

    @Test
    fun translatesContentButKeepsUntranslatedFieldsStable() {
        val english = buildCvContent(Language.English)
        val spanish = buildCvContent(Language.Spanish)

        assertEquals(english.name, spanish.name)
        assertEquals(english.experience.map { it.company }, spanish.experience.map { it.company })
        assertNotEquals(english.experience.map { it.role }, spanish.experience.map { it.role })
        assertNotEquals(english.bio, spanish.bio)
    }

    @Test
    fun printsSectionHeadingsInTheActiveLanguage() {
        val expectedHeadings = mapOf(
            Language.English to listOf("Skills", "Experience", "Projects", "Contact"),
            Language.Spanish to listOf("Habilidades", "Experiencia", "Proyectos", "Contacto"),
        )

        expectedHeadings.forEach { (language, expected) ->
            val document = buildCvContent(language).toPrintDocument()
            val headings = Regex("<h2>(.*?)</h2>").findAll(document).map { it.groupValues[1] }.toList()

            assertEquals(expected, headings)
        }
    }

    @Test
    fun showsTheEmailAsAPlainAddress() {
        Language.entries.forEach { language ->
            val content = buildCvContent(language)

            assertTrue(content.contactLinks.any { it.address.matches(Regex("[^:@/]+@[^:@/]+")) })
            assertFalse("mailto:" in content.toPrintDocument())
        }
    }
}
