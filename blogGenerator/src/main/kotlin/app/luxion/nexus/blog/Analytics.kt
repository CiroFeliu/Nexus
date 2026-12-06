package app.luxion.nexus.blog

const val ANALYTICS_TOKEN_VARIABLE = "CF_WEB_ANALYTICS_TOKEN"

private val analyticsTokenPattern = Regex("[A-Za-z0-9]+")

fun parseAnalyticsToken(raw: String?): String? {
    val token = raw?.trim().orEmpty()
    if (token.isEmpty()) return null
    require(analyticsTokenPattern.matches(token)) { "$ANALYTICS_TOKEN_VARIABLE must contain only ASCII letters and digits" }
    return token
}

fun analyticsSnippet(token: String): String =
    "<script defer src=\"https://static.cloudflareinsights.com/beacon.min.js\" " +
        "data-cf-beacon='{\"token\": \"$token\"}'></script>"
