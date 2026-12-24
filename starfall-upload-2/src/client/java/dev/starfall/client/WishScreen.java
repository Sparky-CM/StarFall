package dev.starfall.client;

import dev.starfall.Net;
import dev.starfall.StarfallMod;
import dev.starfall.wish.WishLogic;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.InputWithModifiers;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;

import java.util.List;

/** Laid out on a 480x270 canvas that is scaled to fit the window. */
public class WishScreen extends Screen {
    private static final Identifier BG = StarfallMod.id("textures/gui/wish_bg.png");
    private static final Identifier CARD = StarfallMod.id("textures/gui/wish_card.png");
    private static final Identifier TAB = StarfallMod.id("textures/gui/tab_lumi.png");
    private static final Identifier PILL = StarfallMod.id("textures/gui/pill_wish.png");
    private static final Identifier DARK = StarfallMod.id("textures/gui/pill_dark.png");
    private static final long METEOR_MS = 1400;
    private static final int BROWN = 0xFF6B5340;

    private enum View { BANNER, DETAILS, HISTORY }

    private Net.State state;
    private List<Integer> results = List.of();
    private long started;
    private boolean chimed = true;
    private View view = View.BANNER;
    private float scale = 1, left, top;

    public WishScreen() { super(Component.literal("Starfall")); }

    @Override
    protected void init() {
        scale = Math.min(width / 480f, height / 270f);
        left = (width - 480 * scale) / 2;
        top = (height - 270 * scale) / 2;
        pill(24, 236, 54, 15, () -> "Details", () -> toggle(View.DETAILS), 0);
        pill(84, 236, 54, 15, () -> "History", () -> toggle(View.HISTORY), 0);
        pill(250, 233, 88, 21, () -> "Wish x1", () -> send(1), 1);
        pill(344, 233, 88, 21, () -> "Wish x10", () -> send(10), 10);
        pill(438, 236, 34, 15, () -> atHome() ? "Leave" : "Back", () -> {
            if (atHome()) {
                onClose();
            } else {
                view = View.BANNER;
                results = List.of();
            }
        }, 0);
    }

    private boolean atHome() { return view == View.BANNER && results.isEmpty(); }

    private void toggle(View next) {
        view = view == next ? View.BANNER : next;
        results = List.of();
    }

    private void send(int count) {
        if (state == null || state.stars() < count) return;
        state = null; // blocks double clicks until the server replies
        view = View.BANNER;
        results = List.of();
        ClientPlayNetworking.send(new Net.Wish(count));
    }

    public void accept(Net.State next) {
        state = next;
        if (!next.results().isEmpty()) {
            results = next.results();
            started = System.currentTimeMillis();
            chimed = false;
        }
    }

    private interface Label { String get(); }

    private void pill(int x, int y, int w, int h, Label label, Runnable action, int cost) {
        addRenderableWidget(new Pill(x, y, w, h, label, action, cost));
    }

    private class Pill extends AbstractButton {
        private final int vx, vy, vw, vh, cost;
        private final Label label;
        private final Runnable action;

        Pill(int x, int y, int w, int h, Label label, Runnable action, int cost) {
            super(Math.round(left + x * scale), Math.round(top + y * scale),
                    Math.round(w * scale), Math.round(h * scale), Component.literal(label.get()));
            vx = x; vy = y; vw = w; vh = h;
            this.label = label;
            this.action = action;
            this.cost = cost;
        }

        @Override
        public void onPress(InputWithModifiers input) { action.run(); }

        @Override
        protected void extractContents(GuiGraphicsExtractor g, int mouseX, int mouseY, float delta) {
            begin(g);
            boolean wish = cost > 0;
            if (cost == 10) {
                int glow = (int) (40 + 50 * Math.abs(Math.sin(System.currentTimeMillis() / 600.0)));
                for (int i = 1; i <= 3; i++) {
                    g.fill(vx + 8 - i * 2, vy - i * 2, vx + vw - 8 + i * 2, vy + vh + i * 2, (glow / i << 24) | 0xFFD45A);
                }
            }
            image(g, wish ? PILL : DARK, vx, vy, vw, vh);
            if (isHoveredOrFocused()) g.fill(vx + 6, vy + vh - 3, vx + vw - 6, vy + vh - 2, 0xFFFFD45A);
            if (wish) {
                boolean enough = state != null && state.stars() >= cost;
                text(g, label.get(), vx + vw / 2f, vy + 3, 0.85f, BROWN, true);
                text(g, "★ x " + cost, vx + vw / 2f, vy + 12, 0.75f, enough ? BROWN : 0xFFD8453C, true);
            } else {
                text(g, label.get(), vx + vw / 2f, vy + 4.5f, 0.75f, 0xFFFFFFFF, true);
            }
            g.pose().popMatrix();
        }

        @Override
        protected void updateWidgetNarration(NarrationElementOutput output) { defaultButtonNarrationText(output); }
    }

    private void begin(GuiGraphicsExtractor g) {
        g.pose().pushMatrix();
        g.pose().translate(left, top);
        g.pose().scale(scale, scale);
    }

    private static void image(GuiGraphicsExtractor g, Identifier id, int x, int y, int w, int h) {
        // Stretches the whole texture over the rectangle.
        g.blit(RenderPipelines.GUI_TEXTURED, id, x, y, 0, 0, w, h, w, h, w, h);
    }

    private void text(GuiGraphicsExtractor g, String s, float x, float y, float size, int color, boolean centered) {
        g.pose().pushMatrix();
        g.pose().translate(x, y);
        g.pose().scale(size, size);
        g.text(font, s, centered ? -font.width(s) / 2 : 0, 0, color, false);
        g.pose().popMatrix();
    }

    private static int color(int stars) {
        return stars == 5 ? 0xFFFFC44D : stars == 4 ? 0xFFB57BFF : 0xFF5BA8E8;
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor g, int mouseX, int mouseY, float delta) {
        image(g, BG, 0, 0, width, height);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mouseX, int mouseY, float delta) {
        begin(g);
        drawHeader(g);
        long elapsed = System.currentTimeMillis() - started;
        if (view == View.HISTORY) drawHistory(g);
        else if (view == View.DETAILS) drawDetails(g);
        else if (results.isEmpty()) drawBanner(g);
        else if (elapsed < METEOR_MS) drawMeteor(g, elapsed / (float) METEOR_MS);
        else drawResults(g, elapsed - METEOR_MS);
        g.pose().popMatrix();
        super.extractRenderState(g, mouseX, mouseY, delta); // buttons on top
    }

    /** Gold double frame with diamond corners. */
    private void frame(GuiGraphicsExtractor g, int x, int y, int w, int h, int fillColor) {
        g.fill(x, y, x + w, y + h, fillColor);
        ring(g, x, y, w, h, 0xFF78563C);
        ring(g, x + 1, y + 1, w - 2, h - 2, 0xFFFFE096);
        ring(g, x + 4, y + 4, w - 8, h - 8, 0x88C49A5C);
        for (int cx : new int[]{x, x + w}) {
            for (int cy : new int[]{y, y + h}) text(g, "✦", cx, cy - 5, 1.2f, 0xFFFFE096, true);
        }
    }

    private static void ring(GuiGraphicsExtractor g, int x, int y, int w, int h, int c) {
        g.fill(x, y, x + w, y + 1, c);
        g.fill(x, y + h - 1, x + w, y + h, c);
        g.fill(x, y + 1, x + 1, y + h - 1, c);
        g.fill(x + w - 1, y + 1, x + w, y + h - 1, c);
    }

    private void twinkles(GuiGraphicsExtractor g) {
        long now = System.currentTimeMillis();
        for (int i = 0; i < 28; i++) {
            float x = (i * 137 + 29) % 480;
            float y = (i * 71 + 13) % 226 + (float) Math.sin(now / 900.0 + i) * 3;
            int alpha = (int) (60 + 180 * Math.abs(Math.sin(now / 700.0 + i * 1.7)));
            text(g, i % 3 == 0 ? "✦" : "·", x, y, i % 3 == 0 ? 0.7f : 1.4f, (alpha << 24) | 0xFFF4C8, true);
        }
    }

    private void drawHeader(GuiGraphicsExtractor g) {
        twinkles(g);
        frame(g, 16, 7, 70, 22, 0xD02C3458);
        text(g, "✦ Wish", 51, 14, 1.1f, 0xFFFFF4D0, true);
        g.fill(150, 17, 210, 18, 0xAAFFE096);
        g.fill(270, 17, 330, 18, 0xAAFFE096);
        text(g, "✦", 213, 13, 0.9f, 0xFFFFE096, true);
        text(g, "✦", 267, 13, 0.9f, 0xFFFFE096, true);
        frame(g, 219, 4, 42, 34, 0xFF3C4890); // selected banner tab
        image(g, TAB, 220, 5, 40, 32);
        image(g, DARK, 396, 8, 70, 19);
        text(g, "★ " + (state == null ? "..." : state.stars()), 431, 14, 0.95f, 0xFFFFE9A8, true);
    }

    private void drawBanner(GuiGraphicsExtractor g) {
        image(g, CARD, 90, 46, 300, 156);
        frame(g, 84, 40, 100, 15, 0xFF3D6FB8);
        text(g, "Character Event Wish", 134, 44, 0.72f, 0xFFFFFFFF, true);
        text(g, "Dawnlight", 100, 60, 1.6f, BROWN, false);
        text(g, "Invocation", 100, 75, 1.6f, 0xFF3D6FB8, false);
        g.fill(100, 91, 188, 92, 0xFFC49A5C);
        text(g, "✦", 192, 87, 0.8f, 0xFFC49A5C, true);
        text(g, "Probability increased!", 100, 96, 0.8f, BROWN, false);
        g.fill(98, 107, 196, 134, 0xE83D6FB8);
        ring(g, 99, 108, 96, 25, 0x99FFE096);
        String[] rule = {"Every 10 wishes is sure to", "include at least one 4★", "or higher reward."};
        for (int i = 0; i < rule.length; i++) text(g, rule[i], 103, 110 + i * 7.5f, 0.65f, 0xFFFFFFFF, false);
        if (state != null) {
            int since = state.since5();
            text(g, "5★ guaranteed within " + (WishLogic.HARD_PITY_5 - since), 100, 139, 0.62f, BROWN, false);
            g.fill(100, 148, 192, 153, 0xFF78563C); // pity meter
            g.fill(101, 149, 191, 152, 0xFFE8D8B8);
            g.fill(101, 149, 101 + 90 * since / WishLogic.HARD_PITY_5, 152, 0xFFF0A030);
            text(g, state.guaranteed() ? "Your next 5★ is Lumi." : "Your next 5★ is 50% Lumi.",
                    100, 157, 0.62f, BROWN, false);
        }
        text(g, "Also featured at 5★:", 100, 170, 0.55f, 0xFF8A7058, false);
        text(g, "Vesper · Cometfall Blade", 100, 177, 0.55f, 0xFF8A7058, false);
        frame(g, 278, 158, 104, 36, 0xD81C2048); // name plate
        text(g, "Lumi", 286, 162, 1.6f, 0xFFFFFFFF, false);
        text(g, "UP!", 340, 162, 0.9f, 0xFFFFC44D, false);
        text(g, "★★★★★", 286, 178, 0.8f, 0xFFFFC44D, false);
        text(g, "The Dawn Fox", 286, 186, 0.65f, 0xFFFFF0D0, false);
    }

    private void drawMeteor(GuiGraphicsExtractor g, float t) {
        int best = 3;
        for (int r : results) best = Math.max(best, WishLogic.Reward.values()[r].stars);
        int c = color(best);
        for (int i = 0; i < 30; i++) {
            float p = t - i * 0.012f;
            if (p < 0) break;
            int x = (int) (480 * (0.1f + 0.45f * p));
            int y = (int) (270 * (0.05f + 0.5f * p * p));
            int s = Math.max(1, 8 - i / 4);
            g.fill(x - s, y - s, x + s, y + s, ((255 - i * 8) << 24) | (c & 0xFFFFFF));
            text(g, "✦", x + (i * 37 % 29) - 14, y + (i * 53 % 31) - 15, 0.9f, 0xFFFFF4C8, true);
            if (i == 0) text(g, "✦", x, y - 14, 3.2f, 0xFFFFFFFF, true);
        }
    }

    private void drawResults(GuiGraphicsExtractor g, long since) {
        if (!chimed) {
            chimed = true;
            minecraft.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.PLAYER_LEVELUP, 1.2f));
        }
        g.fill(0, 0, 480, 227, 0xCC100E28);
        int columns = Math.min(5, results.size());
        int cw = 86, ch = 100;
        int rows = (results.size() + 4) / 5;
        int first = (228 - rows * (ch + 8)) / 2 + 4;
        for (int i = 0; i < results.size() && since > i * 120L; i++) {
            int id = results.get(i);
            WishLogic.Reward reward = WishLogic.Reward.values()[id];
            int x = (480 - columns * cw) / 2 + (i % 5) * cw + 3;
            int y = first + (i / 5) * (ch + 8);
            int rarity = color(reward.stars) & 0xFFFFFF;
            frame(g, x, y, cw - 6, ch, 0xFF1C1A3C);
            for (int band = 0; band < 8; band++) { // rarity glow rising from the bottom
                g.fill(x + 5, y + 72 - band * 8, x + cw - 11, y + 80 - band * 8, ((150 - band * 18) << 24) | rarity);
            }
            image(g, icon(id), x + 12, y + 8, 56, 56);
            text(g, "★".repeat(reward.stars), x + 40, y + 66, 0.9f, color(reward.stars), true);
            int line = y + 77;
            for (var part : font.split(Component.literal(reward.title), 100)) {
                g.pose().pushMatrix();
                g.pose().translate(x + 40, line);
                g.pose().scale(0.68f, 0.68f);
                g.text(font, part, -font.width(part) / 2, 0, 0xFFFFFFFF, false);
                g.pose().popMatrix();
                line += 8;
            }
        }
    }

    private static Identifier icon(int reward) {
        return StarfallMod.id("textures/gui/reward_" + reward + ".png");
    }

    private void drawDetails(GuiGraphicsExtractor g) {
        frame(g, 40, 42, 400, 180, 0xF8F7F2E8);
        String[] odds = {"5★: 0.8% base, rising after 56 wishes, sure by 70",
                "Lumi: 50% of 5★, certain after a miss",
                "4★: 6%, at least 4★ every 10 wishes"};
        for (int i = 0; i < odds.length; i++) text(g, odds[i], 240, 50 + i * 10, 0.8f, BROWN, true);
        for (WishLogic.Reward reward : WishLogic.Reward.values()) {
            int i = reward.ordinal();
            int x = 50 + (i % 3) * 130;
            int y = 86 + (i / 3) * 43;
            g.fill(x, y, x + 122, y + 38, 0x33000000 | (color(reward.stars) & 0xFFFFFF));
            ring(g, x, y, 122, 38, color(reward.stars));
            image(g, icon(i), x + 3, y + 3, 32, 32);
            text(g, "★".repeat(reward.stars), x + 39, y + 7, 0.75f, 0xFFB07818, false);
            text(g, reward.title, x + 39, y + 22, 0.55f, BROWN, false);
        }
    }

    private void drawHistory(GuiGraphicsExtractor g) {
        frame(g, 40, 42, 400, 180, 0xF0161432);
        text(g, "✦ Wish History ✦", 240, 49, 1, 0xFFFFE9A8, true);
        if (state == null) return;
        List<Integer> history = state.history();
        for (int i = 0; i < Math.min(40, history.size()); i++) {
            WishLogic.Reward reward = WishLogic.Reward.values()[history.get(i)];
            int x = 50 + (i % 4) * 97;
            int y = 62 + (i / 4) * 15;
            g.fill(x, y, x + 93, y + 14, 0x33000000 | (color(reward.stars) & 0xFFFFFF));
            image(g, icon(history.get(i)), x + 1, y + 1, 12, 12);
            text(g, reward.title, x + 15, y + 4.5f, 0.5f, color(reward.stars), false);
        }
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
