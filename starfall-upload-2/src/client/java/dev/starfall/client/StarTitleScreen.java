package dev.starfall.client;

import dev.starfall.StarfallMod;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class StarTitleScreen extends Screen {
    private static final Identifier SKY = StarfallMod.id("textures/gui/sky.png");

    public StarTitleScreen() { super(Component.literal("Starfall")); }

    @Override
    protected void init() {
        int y = height / 2 - 20;
        button("Begin Journey", y, () -> minecraft.gui.setScreen(new SelectWorldScreen(this)));
        button("Co-op", y + 24, () -> minecraft.gui.setScreen(new JoinMultiplayerScreen(this)));
        button("Settings", y + 48, () -> minecraft.gui.setScreen(new OptionsScreen(this, minecraft.options, false)));
        button("Classic Menu", y + 72, () -> {
            StarfallClient.classicMenu = true;
            minecraft.gui.setScreen(new TitleScreen());
        });
        button("Quit", y + 96, () -> minecraft.stop());
    }

    private void button(String label, int y, Runnable action) {
        addRenderableWidget(Button.builder(Component.literal(label), b -> action.run())
                .bounds(width / 2 - 75, y, 150, 20).build());
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor g, int mouseX, int mouseY, float delta) {
        g.blit(RenderPipelines.GUI_TEXTURED, SKY, 0, 0, 0, 0, width, height, width, height, width, height);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mouseX, int mouseY, float delta) {
        super.extractRenderState(g, mouseX, mouseY, delta);
        // Gold rails either side of the menu and twinkling stars.
        int menuTop = height / 2 - 26, menuBottom = height / 2 + 102;
        for (int x : new int[]{width / 2 - 84, width / 2 + 82}) {
            g.fill(x, menuTop, x + 2, menuBottom, 0xFFFFE096);
            g.centeredText(font, "✦", x + 1, menuTop - 8, 0xFFFFE096);
            g.centeredText(font, "✦", x + 1, menuBottom, 0xFFFFE096);
        }
        long now = System.currentTimeMillis();
        for (int i = 0; i < 30; i++) {
            int alpha = (int) (50 + 190 * Math.abs(Math.sin(now / 800.0 + i * 1.3)));
            g.centeredText(font, i % 3 == 0 ? "✦" : "·", (i * 173 + 31) % Math.max(1, width),
                    (i * 59 + 7) % Math.max(1, height / 2), (alpha << 24) | 0xFFF4C8);
        }
        g.pose().pushMatrix();
        g.pose().translate(width / 2f, height / 2f - 70);
        g.pose().scale(3, 3);
        g.centeredText(font, "STARFALL", 1, 1, 0xFF78401E);
        g.centeredText(font, "STARFALL", 0, 0, 0xFFFFE9A8);
        g.pose().popMatrix();
        g.centeredText(font, "✦ ~ Wishes ~ ✦", width / 2, height / 2 - 40, 0xFFCFC8FF);
    }

    @Override
    public boolean shouldCloseOnEsc() { return false; }
}
