# Design

## Context

The FERMAX text and the split were decided by Ciro; the wording of both freelance descriptions is his (the earlier one comes from commit 5ec6fea, confirmed as still accurate). This change copies them in; the wording is not up for redesign.

## Decisions

### The main employment leads the timeline

With the new freelance stage starting in March 2026, strict start-date order would put it above FERMAX, as LinkedIn does. Ciro chose to keep FERMAX first because it is the main employment. The requirement now says the current main employment goes first and the rest stays most-recent-first. The entries list keeps its order as written; no sorting is added, since the order is editorial.

Alternative considered: order by start date like LinkedIn. Rejected by Ciro.

### The past title is allowed only in its own entry

`PositioningCopyTest` forbids "Architect" in the hero, the document title and every experience entry, because that title was retired from the public positioning. The 2024 to 2026 freelance stage did carry that title, so the check now leaves out the experience entries that have ended and still applies to the hero, the document title and every current entry.

Alternative considered: a different title for that stage. Rejected by Ciro; it is the title LinkedIn shows.

### Telling the two freelance entries apart

Both entries have company "Freelance". Tests that picked "the" freelance entry by company now pick the current one (no end date).

### Length

The FERMAX text has two sentences. Each description is checked in the running web app at 1280px in both languages against the roughly four lines the spec allows; if one overflows, it goes back to Ciro instead of being shortened.
