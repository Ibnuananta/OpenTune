# API Notes

OpenTune is prepared for legal streaming APIs.

## Jamendo

The current scaffold includes:

- `JamendoApi`
- `MusicRepository`
- `JAMENDO_CLIENT_ID` build config field

## Local API Key

Create `local.properties`:

```properties
JAMENDO_CLIENT_ID=your_jamendo_client_id_here
```

`local.properties` is ignored by Git.

## Adding Another Provider

Create a new package under:

```text
app/src/main/java/com/ibnu/opentune/data/remote/providername/
```

Provider rules:

- The source must be legal.
- No DRM bypass.
- No unauthorized scraping.
- No hidden token harvesting.
