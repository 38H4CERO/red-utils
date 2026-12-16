package net.redct.client.gui.hud.impl;

import net.redct.client.config.ColorSetting;
import net.redct.client.gui.hud.RootScreen;
import net.redct.client.gui.widget.AbsPanel;
import net.redct.client.gui.widget.HPanel;
import net.redct.client.gui.widget.VPanel;
import net.redct.client.gui.widget.impl.*;
import net.redct.client.utils.entity.EntityManager;

public class EntityTrackScreen extends RootScreen {
    private static final EntityManager EM = EntityManager.getInstance();

    // Layout Constants
    private static final int WIDTH      = 440;
    private static final int HEIGHT     = 220;
    private static final int PADDING    = 6;
    private static final int ROW        = 16;
    private static final int SIDEBAR_W  = 70;
    private static final int BULK_BTN_W = 62;
    private static final int ADD_BTN_W  = 50;
    private static final int FOLDER_BTN_W = 62;

    private TextInputWidget search;
    private TextInputWidget addInput;
    private EntityListWidget eList;


    public EntityTrackScreen() {
        super("Tracked Entities", new AbsPanel());

        ScrollableWidget list = new ScrollableWidget(410, 275, true, 0);
        list.setPadding(5,5,5,0,5);

        for (int i = 0; i < 14; i++) {
            list.add(new ButtonWidget(
                    "Item " + i,
                    list.getContentWidth(),
                    20,
                    () -> {}
            ));

        }

        //rootPanel.add(new WindowWidget("a", 20, 20, list));
        HPanel main = new HPanel(0,5,5,5,5);
        main.add(new ButtonWidget("LIST", 50, 300, null));
        HPanel rightUp = new HPanel(0,5);
        rightUp.add(new ButtonWidget("Input", 300, 20, null));
        rightUp.add(new ButtonWidget("Folder", 50, 20, null));
        rightUp.add(new ButtonWidget("+ Add", 50, 20, null));
        VPanel right = new VPanel(0,5);
        right.add(rightUp);
        right.add(list);
        main.add(right);

        rootPanel.add(new WindowWidget("Track Mobs", 300, 200, main));

    }

     private int panelX()   { return (this.width - WIDTH) / 2; }
     private int panelY()   { return (this.height - HEIGHT) / 2; }
     private int sidebarX() { return panelX() + PADDING; }
     private int sidebarY() { return panelY() + PADDING + ROW + PADDING; }
     private int contentX() { return sidebarX() + SIDEBAR_W + PADDING; }
     private int contentW() { return WIDTH - SIDEBAR_W - PADDING * 3; }
     private int tabY(boolean player) { return sidebarY() + 16 + (player ? ROW + 2 : 0); }

}
