# Design

## Context

`deploy.yml` runs on push to `master` and does everything in one job: checkout, JDK 21, Gradle setup, `./gradlew test`, `:webApp:wasmJsBrowserDistribution`, then SSH setup, `rsync` of `webApp/build/dist/wasmJs/productionExecutable/`, Cloudflare purge and live-site checks. No workflow runs on pull requests. Dependabot targets `develop`. See proposal.md for why the `develop` hop goes away.

## Goals / Non-Goals

**Goals:**
- One definition of "test and build" shared by pull requests and the deploy.
- The publishing steps keep their current behaviour byte for byte, apart from where the distribution comes from.

**Non-Goals:**
- Deleting `develop` or closing the Dependabot PRs that target it (done by hand after merge).
- Branch protection rules on GitHub (repository settings, outside the repo's files).
- Changing deploy secrets, the server, Cloudflare or caching headers.

## Decisions

**Reusable `ci.yml` called by `deploy.yml`.** `ci.yml` triggers on `pull_request` to `master` and on `workflow_call`. Its single `build` job sets up JDK 21 and Gradle, runs `./gradlew test` and `./gradlew :webApp:wasmJsBrowserDistribution`, and uploads `webApp/build/dist/wasmJs/productionExecutable/` as a short-lived artifact. `deploy.yml` keeps its triggers (push to `master`, `workflow_dispatch`), its concurrency group and its `production` environment; its first job is `uses: ./.github/workflows/ci.yml`, and the `deploy` job `needs` it and downloads the artifact into the same path the `rsync` step already reads. This is the pattern the taxilane.dev site uses. Alternative considered: duplicate the test/build steps in both workflows; rejected because the two would drift, and a PR check that differs from the deploy's check gives false confidence.

**The deploy job needs no checkout.** After the refactor it only reads the downloaded artifact and secrets, so it doesn't check out the repository or set up Java/Gradle.

**Artifact upload settings.** `retention-days: 7` (long enough to re-run only the failed deploy job a few days later, e.g. after a Cloudflare hiccup), `if-no-files-found: error` so an empty build fails loudly, and `include-hidden-files: true` so a dot-file in the distribution is never dropped silently. Source maps are uploaded too; the `rsync` step already excludes `*.map`, so the published output is unchanged.

**Deploy job only publishes `master`.** `workflow_dispatch` can be started from any ref; the deploy job runs only when the ref is `master`, so a manual run on a feature branch tests and builds it but never publishes an unmerged build.

**Checkout without persisted credentials.** `ci.yml` uses `persist-credentials: false`, since no step pushes, and pull requests run untrusted code.

**Dependabot: keep `target-branch: master` explicit rather than dropping it.** Both are equivalent today since `master` is the default branch; an explicit value documents the intent and survives a future change of the default branch.

## Risks / Trade-offs

- [Every merge publishes immediately] → Pull requests are now tested and built before merge; the deploy still re-runs the same checks and stops before transfer on failure.
- [Artifact transfer adds a little time to each deploy] → Accepted; it guarantees the published files are the tested ones.
- [CI on PRs doesn't block merging unless branch protection requires it] → Ciro can mark the `CI` check as required in the repository settings after this merges.

## Migration Plan

Merge this PR into `master` (it also publishes what `develop` already holds, e.g. the ShogunAi link update). Then, by hand: close the Dependabot PRs on `develop` and let Dependabot open them again against `master` (or comment `@dependabot recreate`), rather than retargeting them, since changing a PR's base doesn't trigger the `CI` workflow; then delete `develop`. Rollback: revert the merge commit; the old single-job `deploy.yml` returns.
