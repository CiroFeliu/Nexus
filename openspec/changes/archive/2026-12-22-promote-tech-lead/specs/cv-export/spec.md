## ADDED Requirements

### Requirement: Exported CV reads naturally in the active language
The system SHALL show the exported CV's section headings in the active language, using the same names as the portfolio's sections, and SHALL show the email as a plain address, without a URI scheme, on every target.

#### Scenario: CV exported in Spanish
- **WHEN** a visitor exports the CV with Spanish active
- **THEN** its section headings read "Habilidades", "Experiencia", "Proyectos" and "Contacto"

#### Scenario: Email in the contact list
- **WHEN** a visitor exports the CV in any language
- **THEN** the email appears as an address that can be copied as it is, without "mailto:"
