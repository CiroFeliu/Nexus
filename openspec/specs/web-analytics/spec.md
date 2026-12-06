# web-analytics Specification

## Purpose

Count visits to every page of the site with Cloudflare Web Analytics' JS snippet, built in from a token that never lands in the repository, and verify on each deploy that the beacon is live.

## Requirements

### Requirement: Every served page loads the analytics beacon
When the build is given a Cloudflare Web Analytics token, the system SHALL include Cloudflare's Web Analytics snippet, carrying that token, just before `</body>` in every HTML page of the web distribution: the portfolio's `index.html`, the blog list page and every post page.

#### Scenario: Production build with a token
- **WHEN** `./gradlew :webApp:wasmJsBrowserDistribution` runs with `CF_WEB_ANALYTICS_TOKEN` set to a valid token
- **THEN** `index.html`, `blog/index.html` and every `blog/<slug>/index.html` load `https://static.cloudflareinsights.com/beacon.min.js` with `defer` and a `data-cf-beacon` attribute holding that token, placed before `</body>`

#### Scenario: Draft preview with a token
- **WHEN** the blog is generated with drafts included and a token
- **THEN** draft post pages carry the snippet like published ones

### Requirement: The token stays out of the repository
The system SHALL read the analytics token at build time from the `CF_WEB_ANALYTICS_TOKEN` environment variable, filled in CI from a repository secret, and SHALL NOT keep it in any committed file.

#### Scenario: Build without a token
- **WHEN** the build runs with `CF_WEB_ANALYTICS_TOKEN` unset or blank
- **THEN** the build succeeds and no page of the distribution references `cloudflareinsights.com`

#### Scenario: Malformed token
- **WHEN** `CF_WEB_ANALYTICS_TOKEN` contains anything other than ASCII letters and digits
- **THEN** the build fails naming the variable, and no page is written with the value

### Requirement: Deploy verifies the beacon is live
The deploy workflow SHALL, when the published `index.html` contains the analytics snippet, fetch the live `/` and `/blog/` from `https://cirofeliu.es` and fail the run if either does not reference the beacon.

#### Scenario: Beacon published
- **WHEN** the published build contains the snippet and the live `/` and `/blog/` reference `static.cloudflareinsights.com/beacon.min.js`
- **THEN** the verification step succeeds

#### Scenario: Beacon missing live
- **WHEN** the published build contains the snippet but the live `/blog/` does not reference the beacon
- **THEN** the workflow run fails and names the page

#### Scenario: Deploy without a token
- **WHEN** the published build contains no snippet
- **THEN** the verification step skips the beacon check and does not fail because of it
