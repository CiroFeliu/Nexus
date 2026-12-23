package app.luxion.nexus.cv

data class CvContent(
    val name: String,
    val role: String,
    val bio: String,
    val headings: Headings,
    val skillCategories: List<SkillCategory>,
    val experience: List<ExperienceEntry>,
    val projects: List<ProjectEntry>,
    val contactLinks: List<ContactLink>,
) {
    data class Headings(
        val skills: String,
        val experience: String,
        val projects: String,
        val contact: String,
    )

    data class SkillCategory(val label: String, val skills: List<String>)

    data class ExperienceEntry(
        val role: String,
        val company: String,
        val dateRange: String,
        val description: String,
    )

    data class ProjectEntry(
        val company: String,
        val name: String,
        val description: String,
        val techStack: List<String>,
        val link: String?,
        val unavailableNote: String?,
    )

    data class ContactLink(val label: String, val address: String)
}
