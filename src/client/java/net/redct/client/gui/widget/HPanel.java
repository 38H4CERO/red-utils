package net.redct.client.gui.widget;

public class HPanel extends Panel {
    public HPanel() {}

    public HPanel(int padding, int gap) {
        this(padding, padding, padding, padding, gap);
    }

    public HPanel(int top, int right, int bottom, int left, int gap) {
        super(top, right, bottom, left, gap);
    }

    @Override
    public void recalculateLayout() {
        int currentX = x + paddingLeft;
        int maxHeight = 0;

        for (int i = 0; i < children.size(); i++) {
            if (i > 0) {
                currentX += this.innerGap;
            }

            Widget child = children.get(i);
            child.setPosition(currentX, y + paddingTop);
            currentX += child.getWidth();
            maxHeight = Math.max(maxHeight, child.getHeight());
        }

        width = currentX - x + paddingRight;
        height = paddingTop + maxHeight + paddingBottom;
    }

    @Override
    public int getWidth() {
        int totalWidth = paddingLeft + paddingRight;
        totalWidth += Math.max(0, children.size() - 1) * this.innerGap;

        for (Widget child : children) {
            totalWidth += child.getWidth();
        }

        return totalWidth;
    }
}