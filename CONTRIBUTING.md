# Contributing to OpenTune

Thanks for your interest in contributing to OpenTune.

## Ground Rules

OpenTune is a legal music streaming client. Contributions must not include:

- Piracy features
- DRM bypassing
- Scraping from services that do not allow it
- Unauthorized downloaders
- Hardcoded private API keys

## Development Workflow

1. Fork the repository.
2. Create a branch:

```bash
git checkout -b feat/your-feature
```

3. Make your changes.
4. Build locally:

```bash
gradle assembleDebug
```

5. Open a pull request.

## Commit Style

Use readable conventional-style messages:

```text
feat: add mini player
fix: handle empty search result
docs: update setup guide
chore: update dependencies
```

## UI Contributions

OpenTune follows the GlassMorPrism design system:

- Dark prism background
- Transparent glass cards
- Soft neon gradient accents
- Rounded corners
- Minimal typography

See `docs/DESIGN_SYSTEM.md`.
