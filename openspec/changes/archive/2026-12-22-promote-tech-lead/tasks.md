# Tasks

## 1. Shared content

- [x] 1.1 Update the hero role, intro and bio in `HeroAboutSection.kt` in both languages
- [x] 1.2 Add the "Mobile Tech Lead" entry and end the "Senior Mobile Developer" one in `ExperienceSection.kt`
- [x] 1.3 Point the LinkedIn link in `ContactSection.kt` to the current profile address
- [x] 1.4 Update `PositioningCopyTest`, `ExperienceSectionTest`, `ContactSectionTest` and `CvContentProviderTest`, which assumed a translated role title
- [x] 1.5 Take the CV headings from the section names and show the email without `mailto:` on the four targets, with tests

## 2. Web shell and project docs

- [x] 2.1 Update title, descriptions, JSON-LD, fallback and LinkedIn address in `index.html`
- [x] 2.2 Redraw `og-image.png` (1200x630) with the new headline
- [x] 2.3 Update the project line in `AGENTS.md`, `README.md` and `openspec/config.yaml`

## 3. Validation

- [x] 3.1 Run `./gradlew test`
- [x] 3.2 Run the web app and check hero, experience and document title in both languages: hero visible without scrolling at 1280x720 and descriptions within about four lines
