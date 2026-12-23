# cv-export Specification

## Purpose

Let a visitor leave the portfolio with a portable, offline artifact (e.g. to pass along internally to a hiring manager) without that artifact drifting from the live portfolio content. The CV is generated on demand from the same shared content model the portfolio sections already render, then delivered through each platform's native download/share/save mechanism.

## Requirements

### Requirement: CV content is derived from shared portfolio content
The system SHALL define a single CV content model in `:shared`, built from the same name/role/bio/skills/experience/projects/contact data already rendered by the portfolio sections, so the exported CV never duplicates or drifts from the live portfolio content.

#### Scenario: Portfolio content changes
- **WHEN** a section's underlying content (e.g. an Experience entry) is updated
- **THEN** the next CV export reflects the updated content automatically, with no separate resume file to edit

### Requirement: CV can be exported to PDF on every target
The system SHALL allow a visitor to export the CV content to a PDF document on `:webApp`, `:androidApp`, `:iosApp`, and `:desktopApp`, using each platform's native PDF/print mechanism.

#### Scenario: User exports the CV
- **WHEN** a visitor triggers the "Download CV" action on any of the four targets
- **THEN** a PDF document containing the current CV content is produced

### Requirement: Exported CV is delivered via the platform's native mechanism
The system SHALL deliver the generated PDF using each platform's idiomatic delivery method: a browser download/print dialog on web, a share/save action on Android and iOS, and a native save dialog on desktop.

#### Scenario: Delivery matches the platform
- **WHEN** the "Download CV" action completes on a given target
- **THEN** the user is offered the PDF through that target's native download, share, or save flow — not a custom in-app viewer

### Requirement: Exported CV reads naturally in the active language
The system SHALL show the exported CV's section headings in the active language, using the same names as the portfolio's sections, and SHALL show the email as a plain address, without a URI scheme, on every target.

#### Scenario: CV exported in Spanish
- **WHEN** a visitor exports the CV with Spanish active
- **THEN** its section headings read "Habilidades", "Experiencia", "Proyectos" and "Contacto"

#### Scenario: Email in the contact list
- **WHEN** a visitor exports the CV in any language
- **THEN** the email appears as an address that can be copied as it is, without "mailto:"
