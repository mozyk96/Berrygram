package org.telegram.ui.berrygram;

/** Dimensions for the compact, icon-only variant of the main navigation. */
public final class BerrygramDesign {
    public static final int MIN_TOUCH_TARGET_DP = 48;
    public static final int COMPACT_TAB_WIDTH_DP = 56;

    private BerrygramDesign() {
    }

    // These IDs select existing red palettes and preserve Telegram's accent import and editor.
    public static int defaultAccentId(String themeName, int fallback) {
        switch (themeName) {
            case "Blue":
                return 6;
            case "Dark Blue":
                return 6;
            case "Night":
                return 3;
            default:
                return fallback;
        }
    }
}
