package itamio.appleskinport;

/** Upstream AppleSkin defaults, hard-coded so the exact visuals/logic stay identical. */
public final class ModConfig {
    private ModConfig() {}
    public static void init() {}
    public static void init(java.nio.file.Path path) {}
    public static final Value SHOW_FOOD_DEBUG_INFO = new Value(true);
    public static final Value SHOW_FOOD_VALUES_IN_TOOLTIP = new Value(true);
    public static final Value ALWAYS_SHOW_FOOD_VALUES_TOOLTIP = new Value(true);
    public static final Value SHOW_SATURATION_OVERLAY = new Value(true);
    public static final Value SHOW_FOOD_VALUES_OVERLAY = new Value(true);
    public static final Value SHOW_FOOD_VALUES_OVERLAY_WHEN_OFFHAND = new Value(true);
    public static final Value SHOW_FOOD_EXHAUSTION_UNDERLAY = new Value(true);
    public static final Value SHOW_FOOD_HEALTH_HUD_OVERLAY = new Value(true);
    public static final Value SHOW_VANILLA_ANIMATION_OVERLAY = new Value(true);
    public static final Value MAX_HUD_OVERLAY_FLASH_ALPHA = new Value(0.65D);

    public static final class Value {
        private final double value;
        Value(double value) { this.value = value; }
        Value(boolean value) { this.value = value ? 1 : 0; }
        public boolean get() { return value != 0; }
        public Number getNumber() { return value; }
    }
}
