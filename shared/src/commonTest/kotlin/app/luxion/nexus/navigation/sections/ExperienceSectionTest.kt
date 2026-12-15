package app.luxion.nexus.navigation.sections

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.runComposeUiTest
import app.luxion.nexus.theme.PortfolioTheme
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalTestApi::class)
class ExperienceSectionTest {

    private val titleEnglish = "Experience"

    private val entriesPerCompany = entries.groupingBy { it.company }.eachCount()

    @Test
    fun rendersTitleAndEveryTimelineEntry() = runComposeUiTest {
        setContent {
            PortfolioTheme {
                ExperienceSection.Content()
            }
        }

        onNodeWithText(titleEnglish).assertExists()
        entriesPerCompany.forEach { (company, count) ->
            onAllNodesWithText(company).assertCountEquals(count)
        }
    }

    @Test
    fun mainEmploymentLeadsAndTheRestGoMostRecentFirst() {
        assertEquals("FERMAX", entries.first().company)
        val rest = entries.drop(1)
        assertEquals(rest.sortedByDescending { it.start.year * 12 + it.start.month }, rest)
    }
}
