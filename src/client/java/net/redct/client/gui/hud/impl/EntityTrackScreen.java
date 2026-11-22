package net.redct.client.gui.hud.impl;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.redct.client.gui.widget.RootPanel;
import net.redct.client.gui.widget.impl.EntityListWidget;
import net.redct.client.gui.widget.impl.TextInputWidget;
import net.redct.client.utils.entity.EntityManager;

public class EntityTrackScreen extends Screen {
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

    private RootPanel rootPanel;
    private TextInputWidget search;
    private TextInputWidget addInput;
    private EntityListWidget eList;


    public EntityTrackScreen() {
        super(Component.literal("Tracked Entities"));
    }

     private int panelX()   { return (this.width - WIDTH) / 2; }
     private int panelY()   { return (this.height - HEIGHT) / 2; }
     private int sidebarX() { return panelX() + PADDING; }
     private int sidebarY() { return panelY() + PADDING + ROW + PADDING; }
     private int contentX() { return sidebarX() + SIDEBAR_W + PADDING; }
     private int contentW() { return WIDTH - SIDEBAR_W - PADDING * 3; }
     private int tabY(boolean player) { return sidebarY() + 16 + (player ? ROW + 2 : 0); }

}
