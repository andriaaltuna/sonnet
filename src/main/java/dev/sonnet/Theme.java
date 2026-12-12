package dev.sonnet;

/** All colors in one place. Change ACCENT to restyle the whole client. */
public final class Theme {
    public static final int BG = 0xE0101018, PANEL = 0xF01A1A26, HEADER = 0xFF232336, TEXT = 0xFFE8E8F0, DIM = 0xFF8A8AA0;
    /** Slowly cycling accent (purple to cyan). */
    public static int accent(double offset) {
        double t = (System.currentTimeMillis() / 2500.0 + offset) % 1.0;
        double k = 0.5 + 0.5 * Math.sin(t * Math.PI * 2);
        int r = (int) (150 - 110 * k), g = (int) (90 + 140 * k), b = 255;
        return 0xFF000000 | (r << 16) | (g << 8) | b;
    }
}
