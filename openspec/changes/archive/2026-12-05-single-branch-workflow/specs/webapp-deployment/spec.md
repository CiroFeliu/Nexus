## ADDED Requirements

### Requirement: Pull requests to master are tested and built before merge
The system SHALL run the project's test suite and the `:webApp` `wasmJs` production build on every pull request that targets `master`, and SHALL report the run as failed when either step fails, so a change that would break the deploy is visible before it is merged.

#### Scenario: Pull request with failing tests
- **WHEN** a pull request targeting `master` contains a change that makes `./gradlew test` fail
- **THEN** the pull request's CI check fails

#### Scenario: Pull request that breaks the production build
- **WHEN** a pull request targeting `master` passes its tests but the `wasmJs` production distribution fails to build
- **THEN** the pull request's CI check fails

#### Scenario: Healthy pull request
- **WHEN** a pull request targeting `master` passes its tests and builds the production distribution
- **THEN** the pull request's CI check succeeds and nothing is published

### Requirement: Deploy publishes the build it validated
The deploy workflow SHALL validate and build with the same steps that check pull requests, and SHALL publish exactly the distribution produced by that run's build, without rebuilding it in the publishing stage.

#### Scenario: Deploy after a merge
- **WHEN** a pull request is merged into `master` and the deploy workflow runs
- **THEN** the files transferred to the server are the distribution produced by that run's test-and-build stage

## MODIFIED Requirements

### Requirement: Push to master triggers an automated deploy
The system SHALL run the deploy workflow whenever a commit is pushed to `master`, building the `:webApp` `wasmJs` production distribution and publishing it to `cirofeliu.es` without any manual step.

#### Scenario: PR merged to master
- **WHEN** a pull request is merged into `master`
- **THEN** the deploy workflow runs automatically and, on success, the updated build is live at `https://cirofeliu.es` with no further action required

#### Scenario: Push to a non-master branch
- **WHEN** a commit is pushed to any branch other than `master`
- **THEN** the deploy workflow does not run

#### Scenario: Manual run on a non-master branch
- **WHEN** the deploy workflow is started by hand on any ref other than `master`
- **THEN** nothing is published to the server
