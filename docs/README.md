# Apple Skin modern port of squeek502

An unofficial **modern port of AppleSkin by squeek502** — the original mod is at
https://github.com/squeek502/AppleSkin and is released under the **Unlicense**.

**Heavy credit:** all original design, logic, HUD visuals, icons, tooltip behavior,
and textures belong to **squeek502**. This repository contains a faithful modern
port by Itamio. The mod name, in-game log line, mod metadata, and this page all
credit squeek502 explicitly.

## What is ported

The exact upstream source (saturation overlay, exhaustion underlay, held-food
hunger/saturation restoration overlay, estimated-health overlay, food values in
tooltips, and the original `icons.png` / hunger outline texture) is ported across
Minecraft 1.20.1 through 26.3 for Fabric, Forge, and NeoForge.

## Verified variants (all green in CI)

| Variant | Build | Launcher |
|---|---|---|
| 1.20.1-fabric | ✅ | ✅ |
| 1.20.1-forge | ✅ | ✅ |
| 1.21.1-fabric | ✅ | ✅ |
| 1.21.1-forge | ✅ | ✅ |
| 1.21.1-neoforge | ✅ | ✅ |
| 1.21.4-fabric | ✅ | ✅ |
| 1.21.4-neoforge | ✅ | ✅ |
| 1.21.8-fabric | ✅ | ✅ |
| 1.21.8-neoforge | ✅ | ✅ |
| 1.21.11-fabric | ✅ | ✅ |
| 1.21.11-neoforge | ✅ | ✅ |
| 26.3-fabric | ✅ | ✅ |
| 26.3-neoforge | ✅ | ✅ |

`26.3-forge` is disabled (ForgeGradle 7.x unresolvable for MC 26.3 in CI).

`build.yml` and `runtime-test.yml` run all 13 variants. Both assert
`APPLESKINMODERN_TEST_RESULT: PASS product=true variant=<variant>` and exactly one
silent init line.

## License / attribution

Upstream AppleSkin is Unlicense (public domain dedication) by squeek502. The
port keeps that license and credits the original author everywhere.

## CurseForge

Published as project **1844187** (`apple-skin-modern-port-of-squeek502`).
All 13 files uploaded and Under Review (status 3). See `docs/PUBLISHING-HOWTO.md`.
EOF
echo done