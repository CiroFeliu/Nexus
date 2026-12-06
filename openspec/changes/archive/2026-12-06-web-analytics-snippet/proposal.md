## Why

`cirofeliu.es` has been registered in Cloudflare Web Analytics with automatic installation for months and has always reported zero visits: Cloudflare never injects its beacon into the portfolio (a Wasm SPA) nor into the static blog pages, even after switching the site from "excluding EU visitors" to "Enable". The same switch worked at once on another site of the same account. Taxilane launches on Monday 2026-12-07 and the posts announcing it link here, so the site needs to count visits before then.

## What Changes

- Every HTML page the site serves (the portfolio's `index.html`, the blog list and each post page) carries Cloudflare's Web Analytics JS snippet just before `</body>`, so visits are counted without depending on Cloudflare's automatic injection.
- The snippet's site token is not committed: the build reads it from the `CF_WEB_ANALYTICS_TOKEN` environment variable, which CI fills from a repository secret of the same name. Without it the build still succeeds and emits no snippet; a token that isn't a plain alphanumeric value fails the build instead of being written into the pages.
- The deploy's live-site check also verifies that the live portfolio and blog list reference the beacon whenever the published build contains it.

## Capabilities

### New Capabilities

- `web-analytics`: privacy-friendly visit counting with Cloudflare Web Analytics on every page of the site, its build-time token and the deploy's check that it is live.

### Modified Capabilities

None.

## Impact

- `:blogGenerator`: a `--analytics-token` option, `BlogConfig.analyticsToken` and the snippet in `BlogPages`; tests.
- `:webApp`: `build.gradle.kts` passes the token to the generator and adds the snippet to `index.html` when resources are processed.
- `.github/workflows/ci.yml` and `deploy.yml`: the secret reaches the build, and the verification step checks the beacon.
- `README.md`: the new secret in the deployment table.
- Ciro: switch the site to "Enable with JS Snippet installation" in Cloudflare and store the token with `gh secret set CF_WEB_ANALYTICS_TOKEN`. No server change: the site sends no Content-Security-Policy header.
