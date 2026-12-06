# Tasks

## 1. Blog generator

- [x] 1.1 Add `analyticsToken: String?` to `BlogConfig` and a `--analytics-token` option to `Main.kt`; blank means absent and a value that isn't `[A-Za-z0-9]+` fails with a message naming `CF_WEB_ANALYTICS_TOKEN`
- [x] 1.2 Render Cloudflare's Web Analytics snippet before `</body>` in `BlogPages` when a token is given
- [x] 1.3 Tests: list and post pages carry the snippet with the token before `</body>`; no page references `cloudflareinsights.com` without a token; a malformed token is rejected; verify with `./gradlew :blogGenerator:test`

## 2. Web app build

- [x] 2.1 In `webApp/build.gradle.kts`, read `CF_WEB_ANALYTICS_TOKEN` with `providers.environmentVariable`, pass it to `generateBlog` as an input and argument, and add the same snippet before `</body>` of `index.html` in the `wasmJs` and `js` resource-processing tasks, validating the token the same way
- [x] 2.2 Build the distribution with and without a dummy token and check `index.html`, `blog/index.html` and a post page

## 3. CI and deploy

- [x] 3.1 `ci.yml`: declare the optional `CF_WEB_ANALYTICS_TOKEN` secret for `workflow_call` and expose it to the build step only
- [x] 3.2 `deploy.yml`: pass the secret to the reused build workflow and, in the verification step, require the beacon on the live `/` and `/blog/` when the downloaded `index.html` contains it
- [x] 3.3 `README.md`: add the secret to the deployment table, noting it is a repository secret and optional

## 4. Validation

- [x] 4.1 Run `./gradlew test` and the Wasm production build
- [ ] 4.2 After the deploy, check in production that `/`, `/blog/` and a post load `beacon.min.js` and that `/cdn-cgi/rum` accepts the beacon
