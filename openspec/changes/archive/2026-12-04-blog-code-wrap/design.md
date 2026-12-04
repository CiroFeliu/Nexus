## Context

`blog.css` renders a fenced code block as `<pre><code>` with `white-space: pre` on the code and `overflow-x: auto` on the `pre`, so a long line makes the block scroll sideways. The archived `add-blog-section` change chose that to keep the page itself from scrolling on phones.

Posts now carry prompts and trimmed Markdown excerpts in code blocks, where a line is a sentence and scrolling sideways to read it is a nuisance on any screen width.

## Goals / Non-Goals

**Goals:**

- No horizontal scroll inside a code block, on any width.
- Keep the author's line breaks and leading indentation.

**Non-Goals:**

- Changing the Markdown renderer or the generated HTML.
- Syntax highlighting, line numbers or a copy button.
- Changing tables, which keep their own horizontal scroll.

## Decisions

### Wrap with `white-space: pre-wrap` and `overflow-wrap: anywhere`

`pre-wrap` keeps spaces, indentation and the author's line breaks, and wraps a line only when it reaches the edge. `overflow-wrap: anywhere` breaks a token with no spaces (a long URL or a hash) so nothing can overflow. The `overflow-x: auto` on `pre` is removed: with both properties nothing is wider than the block, and leaving it would hide a regression instead of showing it.

Copying a wrapped line gives the original line: the wrap is visual, no line break is added to the text.

Alternatives considered:

- Wrap only blocks tagged `text` or `markdown` and keep the scroll for real code. Rejected: two behaviours to remember when writing a post, and a long Kotlin or shell line is just as hidden behind the scrollbar. A wrapped continuation line starts at the left edge, which reads worse than the original indentation, but the posts' code samples are short and authors can still break lines by hand.
- Keep the scroll and ask authors to break long lines by hand. Rejected: it is what the first post with prompts had to do, and it fails silently when someone forgets.

## Risks / Trade-offs

- [A wrapped line of indented code continues at column 0 and can look like a new statement] → Samples in posts are short, and an author who cares about a specific line can break it by hand as before.
- [ASCII diagrams or aligned columns wider than the column lose their alignment when wrapped] → None of the published posts has one; a post that needs it should use an image.
