# Tasks

## 1. Content

- [ ] 1.1 In `ExperienceSection.kt`, replace the FERMAX descriptions with the approved English and Spanish texts
- [ ] 1.2 Split the freelance entry: the current one starts in March 2026; add the "Mobile Systems Architect" / "Arquitecto de Sistemas Móviles" entry from August 2024 to February 2026 with the descriptions from commit 5ec6fea, placed right after it

## 2. Tests

- [ ] 2.1 In `PositioningCopyTest`, pick the current freelance entry and limit the retired-title check to the hero, the document title and the entries without an end date
- [ ] 2.2 Add a test for the order: FERMAX first, then the remaining entries by start date, most recent first
- [ ] 2.3 Run `./gradlew test`

## 3. Validation

- [ ] 3.1 Run the web app and check every description at 1280px in English and Spanish stays within about four lines, and that the exported CV lists the same entries
