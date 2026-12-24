package dev.starfall;

import dev.starfall.entity.ModEntities;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.network.chat.Component;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;

import java.util.function.Function;

public final class ModItems {
    public static final Item WISH_STAR = add("wish_star", Item::new, new Item.Properties());
    public static final Item HONEY_TART = add("honey_tart", Item::new, new Item.Properties()
            .food(new FoodProperties.Builder().nutrition(7).saturationModifier(0.7f).build()));
    public static final Item DAWN_CHARM = add("dawn_charm", p -> new CharmItem(0, p), new Item.Properties().stacksTo(1));
    public static final Item VESPER_CHARM = add("vesper_charm", p -> new CharmItem(1, p), new Item.Properties().stacksTo(1));
    public static final Item EMBER_CHARM = add("ember_charm", p -> new CharmItem(2, p), new Item.Properties().stacksTo(1));
    public static final Item COMET_BLADE = sword("comet_blade", ElementSwordItem.Element.STAR, ToolMaterial.NETHERITE);
    public static final Item TIDE_EDGE = sword("tide_edge", ElementSwordItem.Element.TIDE, ToolMaterial.DIAMOND);
    public static final Item GALE_FANG = sword("gale_fang", ElementSwordItem.Element.GALE, ToolMaterial.DIAMOND);
    public static final Item EMBER_BRAND = sword("ember_brand", ElementSwordItem.Element.EMBER, ToolMaterial.IRON);
    public static final Item HOLLOW_SIGIL = add("hollow_sigil", SigilItem::new, new Item.Properties().stacksTo(16));

    private static Item sword(String name, ElementSwordItem.Element element, ToolMaterial material) {
        return add(name, p -> new ElementSwordItem(element, p), new Item.Properties().sword(material, 3, -2.4f));
    }

    private static Item add(String name, Function<Item.Properties, Item> factory, Item.Properties properties) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, StarfallMod.id(name));
        return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(properties.setId(key)));
    }

    public static void register() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, StarfallMod.id("tab"), FabricCreativeModeTab.builder()
                .title(Component.translatable("itemGroup.starfall"))
                .icon(() -> new ItemStack(WISH_STAR))
                .displayItems((params, out) -> {
                    for (Item i : new Item[]{WISH_STAR, HONEY_TART, DAWN_CHARM, VESPER_CHARM, EMBER_CHARM,
                            COMET_BLADE, TIDE_EDGE, GALE_FANG, EMBER_BRAND, HOLLOW_SIGIL}) out.accept(i);
                })
                .build());
    }
}
