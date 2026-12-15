## MODIFIED Requirements

### Requirement: Experience is shown as a chronological timeline
The Experience/Timeline section SHALL render Ciro's work history as a vertical timeline with each entry showing company, role title, and date range. The current main employment SHALL be the first entry; every other entry SHALL follow in most-recent-first order.

#### Scenario: Section renders timeline entries
- **WHEN** the portfolio shell renders the Experience/Timeline section
- **THEN** each role entry is visible with company, title, and date range, with the current main employment first and the rest in most-recent-first order

#### Scenario: A newer side engagement does not lead the timeline
- **WHEN** a freelance engagement started after the current main employment
- **THEN** it renders right after the main employment, not above it
