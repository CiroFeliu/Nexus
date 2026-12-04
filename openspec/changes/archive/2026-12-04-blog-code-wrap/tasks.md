# Tasks

## 1. Stylesheet

- [x] 1.1 In `blogGenerator/src/main/resources/blog/blog.css`, set `.post-body pre code` to `white-space: pre-wrap` and `overflow-wrap: anywhere`, and remove `overflow-x: auto` from `.post-body pre`
- [x] 1.2 Add tests to `BlogStylesheetTest` asserting the `.post-body pre code` rule wraps (`pre-wrap` and `anywhere`) and the `.post-body pre` rule declares no horizontal overflow; verify with `./gradlew :blogGenerator:test`

## 2. Validation

- [x] 2.1 Run `./gradlew test`
- [x] 2.2 Run the web app with drafts and check, in a post with a code block, that a line wider than the block wraps, a long URL breaks, short lines keep their indentation, and neither the block nor the page scrolls horizontally, at desktop and phone widths
