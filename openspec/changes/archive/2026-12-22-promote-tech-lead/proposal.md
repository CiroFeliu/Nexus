# Proposal

## Why

Ciro is now Mobile Tech Lead, and the role is public. `cirofeliu.es` still presents him as "Product engineer" in the hero, the document title, the meta and Open Graph tags, the preview image, the JSON-LD, the no-JavaScript fallback and the CV, and the FERMAX entry still shows the previous role. The site also links to an old LinkedIn address that no longer resolves.

## What Changes

- Hero: the role title becomes "Mobile Tech Lead" in both languages and the intro adds the team ("I build with AI agents in parallel and teach my team to do the same, from spec to real device." and its Spanish version).
- Bio (used by the CV and the no-JavaScript fallback): the first sentence states the role.
- Experience: a new FERMAX entry, "Mobile Tech Lead", from December 2026; the "Senior Mobile Developer" entry ends that month and its description moves to the past.
- `index.html` and `og-image.png`: same headline as the hero.
- LinkedIn link: the current profile address, in the Contact section, the JSON-LD and the no-JavaScript fallback.
- Exported CV: the section headings follow the active language instead of always being in English, and the email is shown without `mailto:`.
- `AGENTS.md`, `README.md` and `openspec/config.yaml`: the project line follows the headline.

## Non-goals

- Changing the freelance entries, the projects, the skills or the blog.

## Capabilities

### New Capabilities

None.

### Modified Capabilities

- `hero-about-section`: the headline the hero states.
- `experience-section`: every role at the current main employer leads the timeline, not only the current one.
- `web-seo-metadata`: the headline the web shell states.
- `cv-export`: the language of the section headings and how the email is shown.

## Impact

- `HeroAboutSection.kt`, `ExperienceSection.kt`, `ContactSection.kt` and their tests in `shared`.
- The CV content model, its provider and the four targets' exports in `shared`.
- `webApp/src/webMain/resources/index.html` and `og-image.png`.
- `AGENTS.md`, `README.md`, `openspec/config.yaml`.
