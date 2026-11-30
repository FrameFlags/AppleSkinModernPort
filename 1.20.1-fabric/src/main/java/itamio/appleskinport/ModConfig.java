package itamio.appleskinport;

/** Upstream AppleSkin defaults, hard-coded so the exact visuals/logic stay identical. */
public final class ModConfig {
    public static ModConfig INSTANCE = new ModConfig();
    public static void init() {}
    public boolean showFoodValuesInTooltip = true;
    public boolean showFoodValuesInTooltipAlways = true;
    public boolean showFoodDebugInfo = true;
    public boolean showSaturationHudOverlay = true;
    public boolean showFoodValuesHudOverlay = true;
    public boolean showFoodValuesHudOverlayWhenOffhand = true;
    public boolean showFoodExhaustionHudUnderlay = true;
    public boolean showFoodHealthHudOverlay = true;
    public boolean showVanillaAnimationsOverlay = true;
    public float maxHudOverlayFlashAlpha = 0.65f;
}
