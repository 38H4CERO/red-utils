package net.redct.client.gui.widget;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.redct.client.gui.config.UITheme;

import java.util.ArrayList;
import java.util.List;

public abstract class Panel extends AbstractWidget {
    protected final List<Widget> children = new ArrayList<>();

    // TODO: Getters and setters for these
    protected int paddingTop;
    protected int paddingRight;
    protected int paddingBottom;
    protected int paddingLeft;
    protected int innerGap;

    public Panel() {
        this(0, 0, 0, 0, 0);
    }

    public Panel(int top, int right, int bottom, int left, int gap) {
        super(left + right, top + bottom);

        if (top < 0 || right < 0 || bottom < 0 || left < 0 || gap < 0) {
            throw new IllegalArgumentException("Padding cannot be negative");
        }

        paddingTop = top;
        paddingRight = right;
        paddingBottom = bottom;
        paddingLeft = left;
        innerGap = gap;
    }

    public void add(Widget widget) {
        children.add(widget);
        widget.setParent(this);
        recalculateLayout();
    }

    public void remove(Widget widget) {
        children.remove(widget);
        widget.setParent(null);
        recalculateLayout();
    }

    public abstract void recalculateLayout();

    @Override
    public void setPosition(int x, int y) {
        super.setPosition(x, y);
        recalculateLayout();
    }

    @Override
    public void render(GuiGraphicsExtractor graphics, Font font, int mouseX, int mouseY) {
        boolean hasPadding = paddingTop > 0 || paddingRight > 0|| paddingBottom > 0 || paddingLeft > 0;
        boolean hasGaps = innerGap > 0 && children.size() > 1;

        if (hasPadding || hasGaps) {
            graphics.fill(x, y, x + getWidth(), y + getHeight(), UITheme.FRAME_BG);
        }

        for (Widget child : children) {
            child.render(graphics, font, mouseX, mouseY);
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        for (int i = children.size() - 1; i >= 0; i--) {
            if (children.get(i).mouseClicked(mouseX, mouseY, button)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void mouseDragged(double mouseX, double mouseY, int button) {
        for (Widget child : children) {
            child.mouseDragged(mouseX, mouseY, button);
        }
    }

    @Override
    public void mouseReleased(double mouseX, double mouseY, int button) {
        for (Widget child : children) {
            child.mouseReleased(mouseX, mouseY, button);
        }
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY,
                                 double scrollX, double scrollY) {
        for (int i = children.size() - 1; i >= 0; i--) {
            if (children.get(i).mouseScrolled(mouseX, mouseY, scrollX, scrollY))
                return true;
        }

        return false;
    }

    protected final int totalGapSize() {
        return Math.max(0, children.size() - 1) * innerGap;
    }

    // ─── THE FIX: Routing Keyboard Events to Children ───

    @Override
    public boolean charTyped(CharacterEvent event) {
        for (int i = children.size() - 1; i >= 0; i--) {
            if (children.get(i).charTyped(event)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        for (int i = children.size() - 1; i >= 0; i--) {
            if (children.get(i).keyPressed(event)) {
                return true;
            }
        }
        return false;
    }

    public void setPadding(int pad, int gap){
        setPadding(pad, pad, pad, pad, gap);
    }
    public void setPadding(int top, int right, int bottom, int left, int gap){
        paddingTop = top;
        paddingRight = right;
        paddingBottom = bottom;
        paddingLeft = left;
        innerGap = gap;
    }
}