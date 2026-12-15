# Proposal

## Why

The FERMAX entry in the Experience section says little about the role, and the freelance work appears as a single stage since August 2024, while LinkedIn shows two: a mobile freelance stage and, since March 2026, contract work for AI-first product teams. Splitting it marks the point where Ciro pivoted, and the web should match the other profiles.

## What Changes

- FERMAX: new description in English and Spanish. Role, company and dates stay the same.
- Freelance split in two entries:
  - "Contract engineer for AI-first product teams", from March 2026 to the present. Its description keeps the first sentence and now says it runs alongside the full-time role, instead of the line about preferring one or two clients.
  - "Mobile Systems Architect" / "Arquitecto de Sistemas Móviles", from August 2024 to February 2026, with the description the web had before the positioning update.
- Order: the current main employment goes first; every other entry follows from most recent to oldest.
- The CV export picks up the same entries, since it reads them from the Experience content.

## Non-goals

- Changing the S2 Grupo and rudo apps entries.
- Changing the hero, the SEO metadata or the preview image.

## Capabilities

### New Capabilities

None.

### Modified Capabilities

- `experience-section`: the current main employment leads the timeline; the rest stays most-recent-first.

## Impact

- `shared/src/commonMain/kotlin/app/luxion/nexus/navigation/sections/ExperienceSection.kt`.
- `shared/src/commonTest/kotlin/app/luxion/nexus/navigation/sections/PositioningCopyTest.kt` and `ExperienceSectionTest.kt`.
