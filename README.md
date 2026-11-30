# Apple Skin modern port of squeek502

An unofficial **modern port of AppleSkin by squeek502** — the original mod is at
https://github.com/squeek502/AppleSkin and is released under the **Unlicense**.

**Heavy credit:** all original design, logic, HUD visuals, icons, tooltip behavior,
and textures belong to **squeek502**. This repository contains a faithful modern
port by Itamio. The mod name, in-game log line, mod metadata, and this page all
credit squeek502 explicitly.

## What is ported

The exact upstream 26.3 source (saturation overlay, exhaustion underlay, held-food
hunger/saturation restoration overlay, estimated-health overlay, food values in
tooltips, and the original `icons.png` / hunger outline texture) is ported
verbatim apart from package/namespace renames and hard-coded default config.

## Currently verified variants

| Variant | Status |
|---|---|
| 26.3-fabric | Build + launcher green; exact upstream source |
| 26.3-neoforge | Build + launcher green; exact upstream source |

`build.yml` and `runtime-test.yml` currently run these two variants. Both assert
`APPLESKINMODERN_TEST_RESULT: PASS product=true variant=<variant>` and exactly one
silent init line.

## Remaining work (not yet verified)

Directory scaffolds for 1.20.1, 1.21.1, 1.21.4, 1.21.8, 1.21.11 and Forge variants
are present but **not yet compiling**: upstream's older branches use different
Minecraft mappings, and Forge 26.3 has no upstream branch (it needs a real port of
the networking/event layer from NeoForge to Forge). They are excluded from CI until
each one compiles and boots. Do not publish them.

## License / attribution

Upstream AppleSkin is Unlicense (public domain dedication) by squeek502. The
port keeps that license and credits the original author everywhere.
