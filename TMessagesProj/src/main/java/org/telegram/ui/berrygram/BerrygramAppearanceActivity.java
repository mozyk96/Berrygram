package org.telegram.ui.berrygram;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ActionBar.ThemeBind;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalRecyclerView;
import org.telegram.ui.ThemeActivity;

public final class BerrygramAppearanceActivity extends BaseFragment {
    private static final int THEMES = 1;
    private static final int MINI_DOCK = 2;

    private UniversalRecyclerView listView;

    @Override
    protected boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    protected RecyclerListView getListViewForSimpleGlass() {
        return listView;
    }

    @Override
    public View createView(Context context) {
        setHasOwnBackground(true);
        simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        simpleActionBar.setTitle(LocaleController.getString(R.string.BerrygramAppearance));
        simpleActionBar.setActionBarMenuOnItemClick(new ActionBar.ActionBarMenuOnItemClick() {
            @Override
            public void onItemClick(int id) {
                if (id == -1) {
                    finishFragment();
                }
            }
        });
        listView = new UniversalRecyclerView(this, (items, adapter) -> {
            items.add(UItem.asButton(THEMES, R.drawable.berrygram_ic_appearance,
                    LocaleController.getString(R.string.BerrygramThemesAndWallpapers)));
            items.add(UItem.asButtonCheck(MINI_DOCK,
                    LocaleController.getString(R.string.BerrygramMiniDock),
                    LocaleController.getString(R.string.BerrygramMiniDockDescription))
                    .setChecked(BerrygramAppearancePreferences.isMiniDockEnabled()));
        }, (item, view, position, x, y) -> {
            if (item.id == THEMES) {
                presentFragment(new ThemeActivity(ThemeActivity.THEME_TYPE_BASIC));
            } else if (item.id == MINI_DOCK) {
                BerrygramAppearancePreferences.setMiniDockEnabled(!BerrygramAppearancePreferences.isMiniDockEnabled());
                listView.adapter.update(true);
            }
        }, null);
        FrameLayout content = new FrameLayout(context);
        ThemeBind.backgroundColor(content, Theme.key_windowBackgroundWhite, getResourceProvider());
        content.addView(listView, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.MATCH_PARENT));
        fragmentView = content;
        return content;
    }
}
