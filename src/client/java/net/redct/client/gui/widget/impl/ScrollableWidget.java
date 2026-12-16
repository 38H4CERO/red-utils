package net.redct.client.gui.widget.impl;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.redct.client.gui.config.UITheme;
import net.redct.client.gui.widget.Panel;
import net.redct.client.gui.widget.Widget;

import java.util.function.BiConsumer;

public class ScrollableWidget extends Panel {
    private static final int SCROLL_SPEED = 16;
    private static final int HANDLE_WIDTH = 12;

    private final boolean reorderable;
    private double scrollOffset;
    private int contentHeight;

    private Widget dragged;
    private double dragOffset;
    private int originalIndex;

    private Widget activeChild;
    private BiConsumer<Integer, Integer> onReorder;

    public ScrollableWidget(int width, int height, boolean reorderable) {
        this(width, height, reorderable, 0);
    }

    public ScrollableWidget(int width, int height, boolean reorderable, int innerGap) {
        super(0, 0, 0, 0, innerGap);
        this.width = width;
        this.height = height;
        this.reorderable = reorderable;
    }

    @Override
    public void recalculateLayout() {
        contentHeight = totalGapSize();

        for (Widget child : children) {
            contentHeight += child.getHeight();
        }

        scrollOffset = Math.clamp(scrollOffset, 0, getMaxScroll());
        layoutChildren();
    }

    private void layoutChildren() {
        int childX = x + paddingLeft + (reorderable ? HANDLE_WIDTH : 0);
        int currentY = y + paddingTop - (int) scrollOffset;

        for (int i = 0; i < children.size(); i++) {
            if (i > 0) currentY += innerGap;

            Widget child = children.get(i);
            child.setPosition(childX, currentY);
            currentY += child.getHeight();
        }
    }

    @Override
    public void render(GuiGraphicsExtractor graphics, Font font, int mouseX, int mouseY) {
        graphics.fill(x, y, x + width, y + height, UITheme.SETTING_BG);

        int left = x + paddingLeft;
        int top = y;
        int viewportWidth = viewportWidth();
        int viewportHeight = viewportHeight();
        if (viewportWidth == 0 || viewportHeight == 0) return;

        int bottom = top + viewportHeight;
        boolean hovered = isInsideViewport(mouseX, mouseY);

        graphics.enableScissor(left, top, left + viewportWidth, bottom);
        try {
            for (Widget child : children) {
                int rowY = child.getY();
                if (rowY + child.getHeight() <= top) continue;
                if (rowY >= bottom) break;

                child.render(graphics, font, hovered ? mouseX : -1,
                        hovered ? mouseY : -1);

                if (reorderable) {
                    renderHandle(graphics, child);
                }
            }
        } finally {
            graphics.disableScissor();
        }
    }

    private void renderHandle(GuiGraphicsExtractor graphics, Widget child) {
        int centerY = child.getY() + child.getHeight() / 2;

        int color = child == dragged
                ? UITheme.TEXT_PRIMARY
                : UITheme.TEXT_SECONDARY;

        for (int i = -2; i <= 2; i += 2) {
            graphics.fill(x + 3, centerY + i,
                    x + 9, centerY + i + 1, color);
        }
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY,
                                 double scrollX, double scrollY) {
        if (!isHovered(mouseX, mouseY)) return false;

        scrollOffset = Math.clamp(
                scrollOffset - scrollY * SCROLL_SPEED,
                0,
                getMaxScroll()
        );

        layoutChildren();

        if (dragged != null) {
            updateDrag(mouseY);
        }

        return true;
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (!isHovered(mouseX, mouseY)) return false;

        for (int i = 0; i < children.size(); i++) {
            Widget child = children.get(i);

            if (mouseY < child.getY()
                    || mouseY >= child.getY() + child.getHeight()) {
                continue;
            }

            if (reorderable && button == 0
                    && mouseX < x + HANDLE_WIDTH) {

                dragged = child;
                originalIndex = i;
                dragOffset = mouseY - child.getY();
                return true;
            }

            if (child.mouseClicked(mouseX, mouseY, button)) {
                activeChild = child;
                return true;
            }
        }

        return false;
    }

    @Override
    public void mouseDragged(double mouseX, double mouseY, int button) {
        if (dragged != null && button == 0) {
            updateDrag(mouseY);
        } else if (activeChild != null) {
            activeChild.mouseDragged(mouseX, mouseY, button);
        }
    }

    private void updateDrag(double mouseY) {
        int from = children.indexOf(dragged);

        if (from == -1) return;

        int to = from;

        double center = mouseY - dragOffset + dragged.getHeight() / 2.0;

        while (to > 0) {
            Widget previous = children.get(to - 1);

            if (center >= previous.getY() + previous.getHeight())
                break;

            to--;
        }

        while (to < children.size() - 1) {
            Widget next = children.get(to + 1);

            if (center <= next.getY())
                break;

            to++;
        }

        if (from != to) {
            children.remove(from);
            children.add(to, dragged);
            layoutChildren();
        }
    }

    @Override
    public void mouseReleased(double mouseX, double mouseY, int button) {
        if (dragged != null && button == 0) {
            int finalIndex = children.indexOf(dragged);
            dragged = null;

            if (onReorder != null && finalIndex >= 0
                    && originalIndex != finalIndex) {
                onReorder.accept(originalIndex, finalIndex);
            }
        }

        if (activeChild != null) {
            activeChild.mouseReleased(mouseX, mouseY, button);
            activeChild = null;
        }
    }

    public void setOnReorder(BiConsumer<Integer, Integer> onReorder) {
        this.onReorder = onReorder;
    }

    private int viewportWidth() {
        return Math.max(0, width - paddingLeft - paddingRight);
    }

    private int viewportHeight() {
        return Math.max(0, height);
    }

    private boolean isInsideViewport(double mouseX, double mouseY) {
        int left = x + paddingLeft;
        int top = y + paddingTop;

        return mouseX >= left && mouseX < left + viewportWidth()
                && mouseY >= top && mouseY < top + viewportHeight();
    }

    public int getContentWidth() {
        return Math.max(0, viewportWidth() - (reorderable ? HANDLE_WIDTH : 0)) ;
    }

    private int getMaxScroll() {
        return Math.max(0, paddingTop + contentHeight + paddingBottom - height);
    }
}