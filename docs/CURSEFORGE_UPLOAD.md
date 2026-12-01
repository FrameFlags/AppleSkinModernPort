# CurseForge Upload — Apple Skin modern port of squeek502

## Status

- Green CI build run: `46601997498` (13 jars).
- Artifacts downloaded to `/tmp/cf-jars/` (13 jars).
- CurseForge token: `~/.config/curseforge/legacy_api_token` (X-Api-Token).
- Upload endpoint: `POST https://minecraft.curseforge.com/api/projects/<PROJECT_ID>/upload-file`.

## Project creation (manual, one-time)

1. Open https://authors.curseforge.com/ (logged in as FrameFlags/Itamio).
2. Create project: name "Apple Skin modern port of squeek502" (or suffixed if taken),
   classId 6 (Mods), primaryCategoryId 5191 (Utility & QoL), gameId 432.
3. Set descriptionType 5 (Markdown), paste README-derived description with credit section.
4. Upload logo (400x400 PNG, <100KB) — brightened icon acceptable.
5. Set licenseId 2 (Unlicense) via PUT /_api/project-license/<id>/update.
6. Set source via PUT /_api/project-source/<id>/update.
7. Record PROJECT_ID.

## File upload

Run the script below with PROJECT_ID set:

```bash
export PROJECT_ID=<id>
export TOKEN=$(cat ~/.config/curseforge/legacy_api_token)
python3 upload_cf.py
```

## Game version IDs (from fast path)

- Minecraft: 1.20.1=9990, 1.21.1=11779, 1.21.4=12281, 1.21.8=13620, 1.21.11=14406, 26.3=17045
- Loader: Forge=7498, Fabric=7499, NeoForge=10150
- Java: 17=8326, 21=11135, 25=14454
- Environment: Client=9638

## Per-variant metadata

| Variant | MC | Loader | Java | Environment |
|---|---|---|---|---|
| 1.20.1-fabric | 9990 | 7499 | 11135 | 9638 |
| 1.20.1-forge | 9990 | 7498 | 8326 | 9638 |
| 1.21.1-fabric | 11779 | 7499 | 11135 | 9638 |
| 1.21.1-forge | 11779 | 7498 | 11135 | 9638 |
| 1.21.1-neoforge | 11779 | 10150 | 11135 | 9638 |
| 1.21.4-fabric | 12281 | 7499 | 11135 | 9638 |
| 1.21.4-neoforge | 12281 | 10150 | 11135 | 9638 |
| 1.21.8-fabric | 13620 | 7499 | 11135 | 9638 |
| 1.21.8-neoforge | 13620 | 10150 | 11135 | 9638 |
| 1.21.11-fabric | 14406 | 7499 | 11135 | 9638 |
| 1.21.11-neoforge | 14406 | 10150 | 11135 | 9638 |
| 26.3-fabric | 17045 | 7499 | 14454 | 9638 |
| 26.3-neoforge | 17045 | 10150 | 14454 | 9638 |

## Upload script

See `upload_cf.py` (generated). Run with PROJECT_ID and TOKEN env vars.
