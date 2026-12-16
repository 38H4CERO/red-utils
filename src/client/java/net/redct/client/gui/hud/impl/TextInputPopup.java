package net.redct.client.gui.hud.impl;

import net.redct.client.gui.widget.RootPanel;
import net.redct.client.gui.widget.VPanel;
import net.redct.client.gui.widget.impl.ButtonWidget;
import net.redct.client.gui.widget.impl.TextInputWidget;

import java.util.function.Consumer;

public class TextInputPopup extends VPanel {

    public TextInputPopup(String placeholder, Consumer<String> onConfirm) {
        TextInputWidget input = new TextInputWidget(120, 16, placeholder, onConfirm);
        input.setFocused(true);

        ButtonWidget confirmBtn = new ButtonWidget("Confirm", 120, 16, () -> {
            if (!input.getText().isEmpty()) onConfirm.accept(input.getText());
        });

        this.add(input);
        this.add(confirmBtn);
    }
}