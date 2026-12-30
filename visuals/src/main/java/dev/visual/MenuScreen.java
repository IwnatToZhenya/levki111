package dev.visual;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import java.util.function.BooleanSupplier;

public class MenuScreen extends Screen {
    public MenuScreen() {
        super(Component.literal("Visual Client"));
    }

    @Override
    protected void init() {
        toggle(0, "FPS и пинг", () -> Hud.info, () -> Hud.info = !Hud.info);
        toggle(1, "Координаты", () -> Hud.coords, () -> Hud.coords = !Hud.coords);
        toggle(2, "Клавиши", () -> Hud.keys, () -> Hud.keys = !Hud.keys);
    }

    private void toggle(int row, String name, BooleanSupplier state, Runnable flip) {
        addRenderableWidget(Button.builder(text(name, state), b -> {
            flip.run();
            b.setMessage(text(name, state));
        }).bounds(width / 2 - 75, height / 2 - 34 + row * 24, 150, 20).build());
    }

    private static Component text(String name, BooleanSupplier state) {
        return Component.literal(name + ": " + (state.getAsBoolean() ? "ВКЛ" : "ВЫКЛ"));
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
