## MODIFIED Requirements

### Requirement: Blog matches the portfolio's look
The system SHALL style blog pages with the portfolio's design tokens (Geist and Geist Mono fonts, the light and dark colour schemes) and follow the visitor's light/dark preference, keeping long content readable on phone widths with no horizontal page scroll. A line of a code block that doesn't fit the block's width SHALL wrap inside the block, keeping its indentation and the author's line breaks, so a code block never scrolls horizontally.

#### Scenario: Dark preference
- **WHEN** the visitor's system prefers a dark colour scheme
- **THEN** blog pages use the portfolio's dark background, text and accent colours

#### Scenario: Wide code block on a phone
- **WHEN** a code block has a line wider than a phone screen
- **THEN** the line wraps inside the block, and neither the block nor the page scrolls horizontally

#### Scenario: Long line in a code block on a desktop
- **WHEN** a code block has a line wider than the post column on a desktop
- **THEN** the line wraps inside the block and the block shows no horizontal scrollbar

#### Scenario: Long token without spaces in a code block
- **WHEN** a code block has a URL with no spaces that is wider than the block
- **THEN** the URL breaks across lines inside the block instead of overflowing it

#### Scenario: Short lines keep their shape
- **WHEN** a code block's lines all fit the block's width
- **THEN** each line is shown on its own line with its indentation, as written
