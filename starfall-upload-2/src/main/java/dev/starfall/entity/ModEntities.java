package dev.starfall.entity;

import dev.starfall.StarfallMod;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.levelgen.Heightmap;

public final class ModEntities {
    public static final EntityType<FoeEntity> MOSSBLOB =
            add("mossblob", EntityType.Builder.of(FoeEntity::new, MobCategory.MONSTER).sized(0.8f, 0.8f));
    public static final EntityType<FoeEntity> CINDERWISP =
            add("cinderwisp", EntityType.Builder.of(FoeEntity::new, MobCategory.MONSTER).sized(0.6f, 1.2f).fireImmune());
    public static final EntityType<SentinelEntity> SENTINEL =
            add("hollow_sentinel", EntityType.Builder.of(SentinelEntity::new, MobCategory.MONSTER).sized(1.6f, 3.2f));
    public static final EntityType<SpiritEntity> SPIRIT =
            add("spirit", EntityType.Builder.of(SpiritEntity::new, MobCategory.CREATURE).sized(0.6f, 0.9f));

    public static final EntityType<FlyingSpiritEntity> FLYING_SPIRIT =
            add("flying_spirit", EntityType.Builder.of(FlyingSpiritEntity::new, MobCategory.CREATURE).sized(0.6f, 0.9f));

    private static <T extends Entity> EntityType<T> add(String name, EntityType.Builder<T> builder) {
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, StarfallMod.id(name), builder.build(ResourceKey.create(Registries.ENTITY_TYPE, StarfallMod.id(name))));
    }

    public static void register() {
        FabricDefaultAttributeRegistry.register(MOSSBLOB, FoeEntity.attributes(18, 3, 0.25));
        FabricDefaultAttributeRegistry.register(CINDERWISP, FoeEntity.attributes(14, 4, 0.32));
        FabricDefaultAttributeRegistry.register(SENTINEL, FoeEntity.attributes(250, 10, 0.26));
        FabricDefaultAttributeRegistry.register(SPIRIT, SpiritEntity.attributes());
        FabricDefaultAttributeRegistry.register(FLYING_SPIRIT, SpiritEntity.attributes());

        for (EntityType<FoeEntity> type : java.util.List.of(MOSSBLOB, CINDERWISP)) {
            SpawnPlacements.register(type, SpawnPlacementTypes.ON_GROUND,
                    Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
            BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), MobCategory.MONSTER, type, 40, 1, 3);
        }
    }
}
