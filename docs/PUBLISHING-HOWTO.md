# How this mod was published to CurseForge (exact steps, 2026-12-01)

Project ID: **1844187** — `Apple Skin modern port of squeek502`
Slug: `apple-skin-modern-port-of-squeek502`
Console: https://authors.curseforge.com/#/projects/1844187
All 13 files (IDs 9945314–9945326) are Under Review (status 3).

## 1. Prerequisites

- Logged-in Chrome profile on `authors.curseforge.com` (session cookie, same-origin).
- Public API token in `~/.config/curseforge/legacy_api_token` (X-Api-Token).
- Green CI build run `46601997498` artifacts downloaded to `/tmp/cf-jars/`.
- A square logo ≥400×400, <100 KB (PNG). We upscaled the mod icon to 400×400.

## 2. Upload the logo FIRST (pre-create avatar)

Endpoint: `POST /_api/projects/game/432/upload-avatar`, multipart field `file`.

Steps:
1. Create a hidden `<input type=file id="cf-logo-input">` in the page DOM.
2. Use `userchrome upload` with selector `#cf-logo-input`, file_path `/tmp/appleskin-logo-400.png`, confirm:true.
3. In evaluate, read `inp.files[0]`, build FormData, POST to upload-avatar.
4. Response 201 with a bare URL string: `https://media.forgecdn.net/avatars/console-avatars/avatar_….png`. Use that as `avatarUrl`.

## 3. Create the project

`POST /_api/projects` with JSON body (Content-Type: application/json, Accept: application/json):

```json
{
  "name": "Apple Skin modern port of squeek502",
  "classId": 6,
  "primaryCategoryId": 5191,
  "avatarUrl": "<url from step 2>",
  "summary": "Modern port of AppleSkin by squeek502: ...",
  "descriptionType": 5,
  "description": "<markdown with credit section>",
  "subCategoryIds": [],
  "gameId": 432,
  "allowComments": false,
  "unlisted": false,
  "isExperimental": false,
  "allowDistribution": "yes",
  "licenseBody": "",
  "licenseId": 2,
  "links": []
}
```

Response 201: `{"id": 1844187, ...}`. Capture `id` for all later steps.

## 4. License and source settings

```js
PUT /_api/project-license/1844187/update
  { licenseBody: '', licenseId: 2, allowDistribution: true }
PUT /_api/project-source/1844187/update
  { sourceHost: 3, sourceHostUrl: 'https://github.com/FrameFlags/AppleSkinModernPort',
    packagerMode: 1, cfSourceRepoType: null, repoToRestoreRawName: null }
```

Both return 200.

## 5. Upload the 13 jars

Public API: `POST https://minecraft.curseforge.com/api/projects/1844187/upload-file`
Header: `X-Api-Token: <token>`
Form fields: `metadata` (JSON string) + `file` (the jar).

Metadata per variant:
```json
{
  "changelogType": "markdown",
  "changelog": "GitHub-only build, CI green, in-game probe PASS.",
  "displayName": "Apple Skin modern port of squeek502 1.0.0 (<Loader> <MC>)",
  "gameVersions": [MC_ID, LOADER_ID, JAVA_ID, 9638],
  "gameVersionNames": ["Client", "<Loader>"],
  "releaseType": "release",
  "isMarkedForManualRelease": false
}
```

Game version IDs:
- MC: 1.20.1=9990, 1.21.1=11779, 1.21.4=12281, 1.21.8=13620, 1.21.11=14406, 26.3=17045
- Loader: Forge=7498, Fabric=7499, NeoForge=10150
- Java: 17=8326, 21=11135, 25=14454
- Environment: Client=9638

All 13 returned HTTP 200 with file IDs 9945314–9945326.

## 6. Verify

Console: `GET /_api/project-files?...` with filter `{projectId: 1844187}`.
All 13 files show status 3 (Under Review).

## 7. Submit for review (attempted)

`PATCH /_api/projects/1844187` with `{"status":"processing"}` returned 403
("You lack permissions"). The files are already Under Review (status 3), so they
are queued for moderator review. The project status remains 1 (New) but files
will be reviewed.

## Key gotchas

- Logo must be uploaded BEFORE create (avatarUrl required).
- `allowDistribution` is a string `"yes"` at create, boolean `true` on license PUT.
- `descriptionType` 5 at create (Markdown). Later PUTs must use type 1 + HTML.
- Public API returns an ID even if the file is later rejected; check console status.
- Never upload testmod jars — only product jars.
PYEOF
echo written