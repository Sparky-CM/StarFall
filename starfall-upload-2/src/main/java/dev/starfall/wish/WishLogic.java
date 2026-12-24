package dev.starfall.wish;

import java.util.Random;

/** Pure wishing rules (no Minecraft imports, so it can be tested on its own). */
public final class WishLogic {
    public static final int HARD_PITY_5 = 70;
    public static final int SOFT_PITY_5 = 56;
    public static final int HARD_PITY_4 = 10;

    public enum Reward {
        // 5 star (first one is the featured banner reward)
        DAWN_FOX(5, "Lumi, the Dawn Fox"), VESPER_OWL(5, "Vesper, the Night Owl"), COMET_BLADE(5, "Cometfall Blade"),
        // 4 star
        EMBER_SPRITE(4, "Pip, the Ember Sprite"), TIDE_EDGE(4, "Tidecaller Edge"), GALE_FANG(4, "Galewind Fang"),
        // 3 star
        HONEY_TART(3, "Honey Star Tart"), IRON_CACHE(3, "Iron Cache"), XP_PHIAL(3, "Glimmer Phial");

        public final int stars;
        public final String title;
        Reward(int stars, String title) { this.stars = stars; this.title = title; }
    }

    /** Mutable per-player counters. */
    public static final class Pity {
        public int since5;
        public int since4;
        public boolean guaranteed;
    }

    public static double fiveStarChance(int pullNumber) {
        if (pullNumber >= HARD_PITY_5) return 1.0;
        double base = 0.008;
        if (pullNumber <= SOFT_PITY_5) return base;
        return Math.min(1.0, base + 0.07 * (pullNumber - SOFT_PITY_5));
    }

    public static Reward pull(Pity p, Random r) {
        p.since5++;
        p.since4++;
        if (r.nextDouble() < fiveStarChance(p.since5)) {
            p.since5 = 0;
            if (p.guaranteed || r.nextBoolean()) {
                p.guaranteed = false;
                return Reward.DAWN_FOX;
            }
            p.guaranteed = true;
            return r.nextBoolean() ? Reward.VESPER_OWL : Reward.COMET_BLADE;
        }
        if (p.since4 >= HARD_PITY_4 || r.nextDouble() < 0.06) {
            p.since4 = 0;
            return Reward.values()[3 + r.nextInt(3)];
        }
        return Reward.values()[6 + r.nextInt(3)];
    }
}
