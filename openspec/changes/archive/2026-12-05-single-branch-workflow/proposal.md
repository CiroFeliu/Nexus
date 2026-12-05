# Proposal

## Why

Publishing the portfolio takes two pull requests today: a feature PR into `develop`, then a `develop` → `master` PR that triggers the deploy. The second hop adds no review value for a single-maintainer site and delays every fix. At the same time, `./gradlew test` only runs inside the deploy workflow, so nothing checks a pull request before it merges. Once merges go straight to `master`, and therefore straight to `https://cirofeliu.es`, an untested PR would be published.

## What Changes

- Feature pull requests target `master` directly; every merge into `master` deploys to `cirofeliu.es`. `develop` is retired as an integration branch (the branch itself is deleted by hand after this change merges, not by this change).
- A new CI workflow runs on every pull request into `master`: it runs the test suite and builds the `wasmJs` production distribution, so a failing test or a broken build blocks the PR.
- The deploy workflow reuses that CI workflow for testing and building, and publishes exactly the distribution it produced. Everything after the build (transfer, cache purge, live-site checks, caching headers) behaves as today.
- Dependabot opens its pull requests against `master` instead of `develop`.
- `AGENTS.md` describes the single-branch flow: PRs target `master`, each merge deploys, and changes are synced with `master` before archiving.

## Capabilities

### New Capabilities

None.

### Modified Capabilities

- `webapp-deployment`: pull requests into `master` are tested and built before they can merge, and the deploy publishes the same build that its test-and-build stage produced.

## Impact

- `.github/workflows/ci.yml` (new), `.github/workflows/deploy.yml` (refactored to call it), `.github/dependabot.yml`, `AGENTS.md`.
- No application code changes. Deploy secrets, server and Cloudflare configuration are untouched.
- Merging this change publishes everything already on `develop` that `master` lacks.
