## Why

A code block with a line longer than the post column scrolls horizontally. On a desktop that hides the end of the line behind a scrollbar most readers never touch, and it is worse for the blocks that hold a prompt or a sentence rather than code: the reader has to scroll sideways to read plain text. The first post with long prompts had to break its lines by hand to stay readable.

## What Changes

- A line of a code block that doesn't fit its column wraps inside the block instead of making the block scroll horizontally. Indentation and the author's own line breaks are kept.
- The page still never scrolls horizontally because of a code block.
- Nothing changes in the generated HTML, in inline code or in tables.

## Capabilities

### New Capabilities

None.

### Modified Capabilities

- `blog-site`: in "Blog matches the portfolio's look", the scenario for a wide code block changes from scrolling on its own to wrapping its long lines.

## Impact

- `:blogGenerator`: `blog.css` (the `pre` and `pre code` rules) and `BlogStylesheetTest`.
- Every published post: its code blocks wrap from the next deploy. No post needs editing.
- No change to the Markdown renderer, post pages' HTML, URLs or the deploy.
