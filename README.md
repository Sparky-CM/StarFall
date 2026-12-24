# Starfall (Fabric, Minecraft 26.2)

An original anime-fantasy gacha mod.

## Get the .jar (nothing to install)
1. Create a new GitHub repository and upload everything in this folder, including the hidden `.github` folder.
2. Open the **Actions** tab, run **build**, and wait for it to finish.
3. Download **starfall-jar**. Use the jar without "sources" in its name.

Or build locally with JDK 25 and Gradle 9.5.1: `gradle build` (jar appears in `build/libs`).

## Install
Install Fabric Loader for 26.2, then put the jar and Fabric API (26.2) in your `mods` folder.

## Play
- First join gives 20 Wish Stars, then 3 per real day. Press **G** to wish.
- Mossblobs and Cinder Wisps spawn in the dark and drop stars.
- Craft stars: gold ingot surrounded by 4 amethyst shards (makes 2).
- Opening a world-generated chest for the first time gives 2 Wish Stars.
- Explore Mossy Ruins, Ember Towers and the Hollow Citadel (new chunks only; `/locate structure starfall:...`).
- Hollow Sigil (4 obsidian corners, 4 amethyst shards, 1 Wish Star in the middle) summons the boss.
- Charms summon or dismiss spirit companions. The fox walks and uses Dawn Pounce; the owl flies and uses
  Moonfeather Volley; the sprite flies and uses Flare Burst. Swords have a right-click burst.

## Wish odds
| | |
|---|---|
| 5-star | 0.8% base, rising after 56 wishes, guaranteed by 70 |
| Featured | 50%, guaranteed after losing once |
| 4-star | 6%, at least one reward of 4 stars or better every 10 wishes |
