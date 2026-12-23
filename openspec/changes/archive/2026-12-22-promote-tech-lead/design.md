# Design

## Context

The headline and the bio were decided by Ciro and are shared with the other profiles; this change copies them in.

## Decisions

### The promotion is a second entry, not a new title on the old one

Changing the title of the existing entry would either date the new role from February 2025 or, with the new start date, drop almost two years at the company. Two entries show the progression and keep both dates true.

### Both roles at the main employer go together, at the top

The spec put only the current main employment first and the rest by start date, which would place the freelance entry between two roles at the same company. The roles at the current main employer now lead the timeline together, most recent first. The list order stays editorial, with no sorting code.

### The role title is the same in both languages

"Mobile Tech Lead" is the job title used in Spanish too, so it is not translated. The experience spec already allows it.

### The CV headings come from the section names

Each target wrote its own English headings. They now come with the CV content, taken from `PortfolioSection`'s labels, so no target can leave them untranslated.

### The preview image is redrawn over the current one

The text area is repainted at 1200x630 with the Geist fonts in `composeResources/font`, leaving the photo untouched. The longer statement takes three lines. The page that draws it is a throwaway, not committed.
