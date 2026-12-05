# Tasks

## 1. CI and deploy workflows

- [x] 1.1 Add `.github/workflows/ci.yml` (on `pull_request` to `master` and `workflow_call`) that runs `./gradlew test`, builds `:webApp:wasmJsBrowserDistribution` and uploads the distribution as an artifact; verify with actionlint (or a YAML parse) that it is valid
- [x] 1.2 Refactor `.github/workflows/deploy.yml` so its first job calls `ci.yml` and the deploy job downloads the artifact into `webApp/build/dist/wasmJs/productionExecutable/`, leaving the SSH, rsync, purge, verification and key-removal steps unchanged; verify with actionlint and a diff showing those steps untouched

## 2. Branch configuration and guidelines

- [x] 2.1 Point both `target-branch` entries in `.github/dependabot.yml` at `master`; verify `grep develop .github` returns nothing
- [x] 2.2 Update `AGENTS.md`: PRs target `master`, each merge deploys to `cirofeliu.es`, sync with `master` before archiving, no develop/releases wording; verify `grep -n develop AGENTS.md README.md openspec/specs` returns nothing

## 3. Validation

- [x] 3.1 Run `./gradlew test` locally and the Wasm distribution build; verify both succeed

## Workflow follow-up

- Run `code-review high`, fix findings, archive the change, make the implementation commit, push and open the PR against `master`.
- After merge (Ciro): close the Dependabot PRs on `develop` so Dependabot reopens them against `master`, delete `develop`, optionally make the `CI` check required.
