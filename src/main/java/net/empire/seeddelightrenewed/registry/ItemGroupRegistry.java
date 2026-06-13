package net.empire.seeddelightrenewed.registry;

import net.empire.seeddelightrenewed.SeedDelightRenewed;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ItemGroupRegistry {

    public static ItemGroup SEED_DELIGHT_GROUP;

    public static void init() {
        SEED_DELIGHT_GROUP = Registry.register(Registries.ITEM_GROUP,
                new Identifier(SeedDelightRenewed.MOD_ID, SeedDelightRenewed.MOD_ID),
                FabricItemGroup.builder()
                        .icon(() -> new ItemStack(ItemRegistry.ACORN))
                        .displayName(Text.translatable("item_group.seeddelight.seed_delight_table"))
                        .entries((ctx, entries) -> ItemRegistry.CREATIVE_TAB_ITEMS.forEach(entries::add))
                        .build());
    }
}
