package org.telegram.ui.berrygram;

import org.telegram.messenger.MessagesController;

/** Device-wide navigation appearance shared by all accounts. */
public final class BerrygramAppearancePreferences {
    private static final String MINI_DOCK = "berrygram_mini_dock";

    private BerrygramAppearancePreferences() {
    }

    public static boolean isMiniDockEnabled() {
        return MessagesController.getGlobalMainSettings().getBoolean(MINI_DOCK, false);
    }

    public static void setMiniDockEnabled(boolean enabled) {
        MessagesController.getGlobalMainSettings().edit().putBoolean(MINI_DOCK, enabled).apply();
    }
}
