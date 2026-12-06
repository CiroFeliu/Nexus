## Context

Cloudflare Web Analytics can count visits in two ways: automatic installation, where Cloudflare's proxy injects `static.cloudflareinsights.com/beacon.min.js` into HTML responses, or a JS snippet the site serves itself. Automatic installation has never worked for `cirofeliu.es`: on 2026-12-06 the beacon was missing from the portfolio and from the blog's static pages, which do end in `</body>`, and no `no-transform` or CSP header explains it. The snippet route removes the dependency on the proxy rewriting HTML.

The site has two kinds of HTML: the portfolio's hand-written `webApp/src/webMain/resources/index.html`, copied into the distribution by the Kotlin/Wasm resource processing, and the blog pages produced by `:blogGenerator` through `:webApp:generateBlog`.

## Goals / Non-Goals

**Goals:**

- The beacon loads on every page the site serves, from the next deploy.
- The token never lands in the repository; a build without it (local builds, forks) works and stays free of analytics.

**Non-Goals:**

- Tracking in-app navigation of the Compose SPA as separate page views: the portfolio has a single URL.
- Analytics on the Android, iOS and desktop apps.
- Cookies, consent banners or any other analytics provider. Cloudflare Web Analytics sets no cookies and stores no personal data.

## Decisions

- **Token from the `CF_WEB_ANALYTICS_TOKEN` environment variable.** `AGENTS.md` forbids committing analytics IDs tied to a private account. Gradle reads it with `providers.environmentVariable`, which is configuration-cache friendly and works the same in CI and locally. CI maps the repository secret onto that variable only in the build step. The token is public once deployed (it is in every page's HTML), so the rule is about the repository, not about secrecy of the value.
- **Token validated before use.** The value is inserted into HTML attributes; a value that isn't `[A-Za-z0-9]+` fails the build with a clear message instead of being escaped, because any such value is a mistake when pasting the secret. Blank counts as absent.
- **One snippet format, rendered in two places.** The blog generator renders it in `BlogPages`, covered by unit tests. `index.html` gets the same snippet from a `filesMatching("index.html")` filter on the `:webApp` resource-processing tasks, inserted before `</body>`. A placeholder in `index.html` was rejected: it would be an HTML comment that ships as-is when there is no token. The filter is not unit-tested; the deploy's live check covers it.
- **Snippet before `</body>` with `defer`.** It's Cloudflare's own snippet, `<script defer src="https://static.cloudflareinsights.com/beacon.min.js" data-cf-beacon='{"token": "<token>"}'></script>`. It doesn't block rendering of the Wasm app or of the posts.
- **Live check keyed on the published build, not on the secret.** The deploy job checks the downloaded `index.html`: if it contains the beacon, the live `/` and `/blog/` must contain it too. That way the deploy job needs no access to the secret and a deploy without the token doesn't fail.

## Risks / Trade-offs

- [Cloudflare's automatic injection starts working later and the beacon loads twice] → The site is switched to "Enable with JS Snippet installation", which turns automatic injection off.
- [The secret is set at environment level instead of repository level] → The build job of the deploy runs outside the `production` environment, so the secret must be a repository secret; the README says so.
- [The token changes in Cloudflare] → Update the secret and rerun the deploy; no code change.

## Migration Plan

1. Merge with the secret already set, or set it and rerun the deploy workflow.
2. Check in production that `/`, `/blog/` and a post load `beacon.min.js` and that the beacon's `POST /cdn-cgi/rum` succeeds.
3. Rollback: delete the secret and rerun the deploy, or revert the merge.
