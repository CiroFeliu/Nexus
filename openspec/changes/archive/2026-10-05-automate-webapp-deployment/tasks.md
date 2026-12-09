## 1. Cloudflare & DNS setup (manual, one-time)

- [x] 1.1 Add `cirofeliu.es` as a new zone in Cloudflare; point the domain's nameservers at Cloudflare
- [x] 1.2 Create proxied (orange-cloud) A records for `cirofeliu.es` and `www.cirofeliu.es`, pointing at the server's current public IP
- [x] 1.3 Generate a Cloudflare Origin Certificate for `cirofeliu.es` + `www.cirofeliu.es`; set the zone's SSL/TLS mode to Full (strict)
- [x] 1.4 Set up a dynamic-DNS job for the `cirofeliu.es` zone (proxied records)

## 2. Server-side hosting setup (manual, one-time)

- [x] 2.1 Create a new `docker-compose.yml` and `Caddyfile` on the server, with the standard security-header block
- [x] 2.2 Configure the Caddyfile: `cirofeliu.es` serves the deploy target directory as static root with the standard security headers (HSTS, X-Content-Type-Options, X-Frame-Options, Referrer-Policy, Permissions-Policy); `www.cirofeliu.es` 301-redirects to `cirofeliu.es`; both use the Cloudflare Origin Certificate (no Caddy automatic HTTPS)
- [x] 2.3 `docker compose up -d` and verify Caddy starts cleanly
- [x] 2.4 Restrict 80/443 in the firewall to Cloudflare's published IP ranges only (not `allow from any`) — this is the actual boundary protecting the origin
- [x] 2.5 Verify `https://cirofeliu.es` and `https://www.cirofeliu.es` resolve, redirect correctly, and present a valid TLS handshake, before wiring up CI
- [x] 2.6 Verify a direct request to the server's IP on 80/443 (bypassing Cloudflare) is dropped, confirming the allow-list actually works

## 3. Deploy credential

- [x] 3.1 Generate a new, dedicated deploy-only SSH key pair — never reuse any other key
- [x] 3.2 Install the public half on the server, restricted to write-only transfers into the deploy target directory with rsync's own restricted mode — not a hand-rolled wrapper
- [x] 3.3 Verify the key can rsync into the deploy directory and is rejected for anything else (interactive shell, other paths, other commands)
- [x] 3.4 Add the private half as a GitHub Actions encrypted secret (e.g. `NEXUS_DEPLOY_SSH_KEY`), plus host/user/path as secrets or workflow env vars

## 4. GitHub Actions workflow

- [x] 4.1 Add `.github/workflows/deploy.yml` triggered on `push` to `master`
- [x] 4.2 Workflow step: checkout, set up JDK/Gradle
- [x] 4.3 Workflow step: `./gradlew test` (workflow stops here on failure, nothing published)
- [x] 4.4 Workflow step: `./gradlew :webApp:wasmJsBrowserDistribution`
- [x] 4.5 Workflow step: `rsync` the `productionExecutable` output to the server over SSH using the deploy key secret
- [x] 4.6 Confirm the workflow does not trigger on pushes to branches other than `master`

## 5. Validation

- [x] 5.1 Merge this change's branch to `master` and watch the workflow run end to end
- [x] 5.2 Verify `https://cirofeliu.es` serves the current build, with valid TLS and the expected security headers
- [x] 5.3 Push a trivial follow-up commit to `master` and confirm the site updates automatically with no manual step

## 6. Docs

- [x] 6.1 Confirm `AGENTS.md`'s Project section deployment note matches the final shipped setup
- [x] 6.2 Document the new deploy-only SSH key's existence and scope privately (not in this repo), so future sessions know it exists and what it is for
