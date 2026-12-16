package net.redct.client.gui.widget;

public class VPanel extends Panel {
    public VPanel() {}

    public VPanel(int padding, int gap) {
        this(padding, padding, padding, padding, gap);
    }

    public VPanel(int top, int right, int bottom, int left, int gap) {
        super(top, right, bottom, left, gap);
    }

    @Override
    public void recalculateLayout() {
        int currentY = y + paddingTop;
        int maxWidth = 0;

        for (int i = 0; i < children.size(); i++) {
            if (i > 0) {
                currentY += this.innerGap;
            }

            Widget child = children.get(i);
            child.setPosition(x + paddingLeft, currentY);
            currentY += child.getHeight();
            maxWidth = Math.max(maxWidth, child.getWidth());
        }

        width = paddingLeft + maxWidth + paddingRight;
        height = currentY - y + paddingBottom;
    }

    @Override
    public int getHeight() {
        int totalHeight = paddingTop + paddingBottom;
        totalHeight += Math.max(0, children.size() - 1) * this.innerGap;

        for (Widget child : children) {
            totalHeight += child.getHeight();
        }

        return totalHeight;
    }
}