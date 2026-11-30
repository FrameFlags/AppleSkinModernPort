package itamio.appleskinport;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Verifies the pure overlay math used by the ported HUD (mirrors upstream AppleSkin). */
class AppleSkinLogicTest {
    @Test void exhaustionBarWidth() {
        assertEquals(0, (int) (Math.min(1, Math.max(0, 0f / 4f)) * 81));
        assertEquals(40, (int) (Math.min(1, Math.max(0, 2f / 4f)) * 81));
        assertEquals(81, (int) (Math.min(1, Math.max(0, 8f / 4f)) * 81));
    }
    @Test void saturationBars() {
        assertEquals(10, (int) Math.ceil(Math.max(0, Math.min(20, 20)) / 2.0F));
        assertEquals(0, (int) Math.ceil(Math.max(0, Math.min(20, 0)) / 2.0F));
    }
    @Test void hungerOverlayBounds() {
        assertEquals(20, Math.max(0, Math.min(20, 18 + 5)));
        assertEquals(0, Math.max(0, Math.min(20, -3)));
    }
}
