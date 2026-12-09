## Context

Nexus's `:webApp` is a pure static SPA: one scrollable page, no server-side routing (`navigation-shell`), no backend or form submission (`contact-section`). Ciro runs his own self-hosted server (Docker-based). `cirofeliu.es` is a brand-new, separate Cloudflare zone — nothing is wired up for it yet, and this change is the first time this server serves a Cloudflare-proxied domain with an Origin Certificate. Deploying needs its own minimally-scoped write credential, never a reuse of any existing one.

## Goals / Non-Goals

**Goals:**
- A push to `master` ends with the current build live at `cirofeliu.es`, no manual step beyond the one-time initial setup.
- Match the server's existing conventions (Caddy in Docker Compose, Cloudflare-managed DNS/TLS, standard security headers) instead of introducing a new pattern for this one domain.
- Keep the deploy credential minimally scoped — write access to exactly the one path it needs, nothing else.

**Non-Goals:**
- `js` fallback target — deferred; this change ships `wasmJs` only.
- Any backend or dynamic serving — output is static files only.
- Preview/staging environments or zero-downtime/blue-green deploys — v1 is a simple overwrite on each deploy.
- Automating the firewall change or the initial Cloudflare zone creation — one-time manual setup, listed in `tasks.md`, performed by Ciro.

## Decisions

1. **Transfer mechanism: `rsync` over SSH, not a Docker image push.** The build output is static files; rsyncing the `wasmJs` distribution to a fixed path is simpler than building/pushing/pulling an image per deploy, and Caddy just serves that path as its `root`. Alternative considered: bake the build into a Docker image each deploy and `docker compose up -d`; rejected as unnecessary complexity for static files.
2. **Deploy credential: a brand-new, single-purpose SSH key**, restricted server-side to write-only transfers into the deploy target directory with rsync's own restricted mode rather than a hand-rolled wrapper, which is easy to get wrong (path traversal through rsync's own arguments). Never reuse any other key for this.
3. **Server-side serving: Caddy in Docker Compose**, in its own directory on the server, with the standard security headers. Caddy's listeners are kept subject to the host firewall, so the Cloudflare-only allow-list in Decision 7 cannot be bypassed by the container's port publishing. The exact layout and paths are documented privately, not in this repo.
4. **TLS: Cloudflare Origin Certificate + Full (strict) SSL, not Caddy's automatic Let's Encrypt.** A proxied record means Cloudflare's edge terminates the public-facing TLS handshake, so an automatic ACME HTTP-01 challenge from the origin would depend on Cloudflare passing it through cleanly and would need to re-issue every 90 days. An Origin Certificate is issued once (15-year validity), requires no ACME dance behind the proxy, and is exactly what Full (strict) mode expects.
5. **DNS: proxied (orange-cloud) A record for `cirofeliu.es`.** This is a website — proxying it gets Cloudflare's CDN/WAF for free and matches the point of buying the domain for a public portfolio. The record is kept current by a dynamic-DNS job for this zone.
7. **Origin firewall: ports 80/443 allow only Cloudflare's published IP ranges, not `any`.** Proxying alone doesn't protect an origin whose address becomes known: anyone with the IP could bypass Cloudflare's proxy (WAF, rate limiting, DDoS mitigation) and hit the origin directly. Restricting the ports to Cloudflare's IP list closes that gap; the alternative (Cloudflare Authenticated Origin Pulls / mTLS) is stronger but adds cert-pinning complexity not justified for v1.
6. **CI trigger: GitHub Actions `on: push: branches: [master]`**, running `./gradlew :webApp:wasmJsBrowserDistribution` then `rsync`-ing the resulting `productionExecutable` output to the server. `master` is already defined as the release branch in `AGENTS.md`, so a push there (i.e. a merged PR) is already the "ship it" signal — no extra tagging step needed.

## Risks / Trade-offs

- [Overwrite-on-deploy means a broken build can go live with no rollback path] → `./gradlew test` runs as a required step before `rsync`; a failing build/test never reaches the transfer step. Recovery from a bad-but-passing deploy is `git revert` + re-push, not an infra-level rollback — acceptable for v1's traffic/risk profile.
- [New deploy SSH key is a new secret surface] → Scope it tightly (restricted to one path, no interactive shell), store only as a GitHub Actions encrypted secret, document that it must never be reused for anything else.
- [This is the server's first Cloudflare-proxied domain and first Origin Certificate — no prior art here to lean on] → Validate manually end-to-end (curl from outside the network, TLS handshake, security headers, SSL mode) before pointing the CI workflow at it; treat group 1-2 of `tasks.md` as genuinely exploratory, not a known-good recipe being repeated.
- [Another web server on the same host would conflict on ports 80/443] → Not a problem today; resolving it (e.g. a single shared Caddy instance with multiple site blocks) is out of scope for this change.
- [Proxying `cirofeliu.es` does not by itself hide the origin] → The firewall allow-lists only Cloudflare's published IP ranges on 80/443 (see Decision 7); direct-IP requests are dropped regardless of what the attacker knows.
- [The firewall change and Cloudflare zone setup are manual, one-time steps outside CI] → Listed explicitly as prerequisite tasks so they're never silently assumed done; the workflow fails loudly (SSH/DNS unreachable) if skipped, rather than silently no-op-ing.

## Migration Plan

1. One-time manual: Cloudflare zone/DNS record + Origin Certificate for `cirofeliu.es`; firewall rule for 80/443.
2. One-time manual: create the new Compose + Caddyfile directory on the server, `docker compose up -d`.
3. One-time manual: generate the deploy-only SSH key pair, install the public half server-side restricted to the deploy transfer, add the private half as a GitHub Actions secret.
4. Land `.github/workflows/deploy.yml` in this repo (this change).
5. First deploy: merge this change to `master`, watch the Action run, verify `https://cirofeliu.es` serves the current build.

Rollback: revert the merge commit on `master` (re-triggers the workflow with the prior build) — no separate infra-level rollback mechanism in v1.

## Open Questions

- ~~`www.cirofeliu.es` handling~~ — resolved: `www.cirofeliu.es` gets its own proxied A record and a Caddy site block that 301-redirects to `https://cirofeliu.es{uri}`; it never serves content directly.
- ~~Exact deploy target path server-side~~ — resolved; documented privately, not in this repo.
