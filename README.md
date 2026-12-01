# ⚠️ MANDATORY: READ THIS FIRST (AI AGENTS)

> **This is the entry point for ALL AI agents working in this repository.**
> Before doing ANY work, you MUST read this file and then read EVERY file listed
> in the "Documentation index" section below. Do not skip. Do not assume.
> Read them in order. Then proceed with the task.

## Project

Apple Skin modern port of squeek502 — unofficial modern port of AppleSkin by squeek502
(Unlicense). Supports Minecraft 1.20.1 through 26.3 on Fabric, Forge, NeoForge.

## Documentation index (READ ALL OF THESE FIRST)

All documentation lives in the `docs/` folder. Read them in this order:

1. `docs/README.md` — project overview, verified variants, license/attribution, CurseForge link.
2. `docs/MOD-TESTING.md` — all build/runtime fixes applied, how to run real launcher tests, troubleshooting.
3. `docs/CURSEFORGE_UPLOAD.md` — CurseForge upload script usage and game-version ID mapping.
4. `docs/PUBLISHING-HOWTO.md` — exact step-by-step of how this mod was published to CurseForge (project 1844187).

## Rules for agents

- Always read all four docs above before making changes.
- Credits: squeek502 (original AppleSkin, Unlicense) + Itamio (port). Never remove.
- Do not publish 26.3-forge (disabled in CI).
- CI must stay green: `build.yml` (13 variants) + `runtime-test.yml` (all legs).
- Icon brightened 20% — do not revert.
- When adding docs, put them in `docs/` and update this index.

## Quick facts

- Repo: FrameFlags/AppleSkinModernPort (main)
- CurseForge project: 1844187 (apple-skin-modern-port-of-squeek502), 13 files Under Review
- Green CI runs: build 46601997498, runtime 46601997610
EOF
echo written