## MODIFIED Requirements

### Requirement: Experience is shown as a chronological timeline
The Experience/Timeline section SHALL render Ciro's work history as a vertical timeline with each entry showing company, role title, and date range. The roles at the current main employer SHALL be the first entries, most recent first; every other entry SHALL follow in most-recent-first order.

#### Scenario: Section renders timeline entries
- **WHEN** the portfolio shell renders the Experience/Timeline section
- **THEN** each role entry is visible with company, title, and date range, with the roles at the current main employer first and the rest in most-recent-first order

#### Scenario: A newer side engagement does not lead the timeline
- **WHEN** a freelance engagement started after Ciro joined the current main employer
- **THEN** it renders right after the roles at the main employer, not above or between them

#### Scenario: Promotion at the main employer
- **WHEN** the main employer has a current role and an ended one
- **THEN** each has its own entry with its own dates, with the current role first
