package net.empire.seeddelightrenewed;

import net.empire.seeddelightrenewed.registry.BlockRegistry;
import net.empire.seeddelightrenewed.registry.ItemGroupRegistry;
import net.empire.seeddelightrenewed.registry.ItemRegistry;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.loot.v2.LootTableEvents;
import net.minecraft.block.ComposterBlock;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.Items;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.condition.AnyOfLootCondition;
import net.minecraft.loot.condition.InvertedLootCondition;
import net.minecraft.loot.condition.MatchToolLootCondition;
import net.minecraft.loot.condition.SurvivesExplosionLootCondition;
import net.minecraft.loot.condition.TableBonusLootCondition;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.function.ExplosionDecayLootFunction;
import net.minecraft.loot.function.SetCountLootFunction;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;
import net.minecraft.predicate.NumberRange;
import net.minecraft.predicate.item.EnchantmentPredicate;
import net.minecraft.predicate.item.ItemPredicate;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SeedDelightRenewed implements ModInitializer {

    public static final String MOD_ID = "seeddelight";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static final Identifier CHERRY_LEAVES_ID   = new Identifier("minecraft", "blocks/cherry_leaves");
    private static final Identifier OAK_LEAVES_ID      = new Identifier("minecraft", "blocks/oak_leaves");
    private static final Identifier DARK_OAK_LEAVES_ID = new Identifier("minecraft", "blocks/dark_oak_leaves");
    private static final Identifier SPRUCE_LEAVES_ID   = new Identifier("minecraft", "blocks/spruce_leaves");

    @Override
    public void onInitialize() {
        BlockRegistry.init();
        ItemRegistry.init();
        ItemGroupRegistry.init();
        registerCompostables();
        registerLootModifications();
        LOGGER.info("Seed Delight initialized!");
    }

    private static void registerCompostables() {
        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ItemRegistry.ACORN, 0.3f);
        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ItemRegistry.ACORN_KERNEL, 0.3f);
        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ItemRegistry.PINECONE, 0.3f);
        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ItemRegistry.PINE_NUT_KERNEL, 0.3f);
        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ItemRegistry.SUNFLOWER_SEED, 0.3f);
        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ItemRegistry.DRIED_WATERMELON_SEED, 0.3f);
        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ItemRegistry.DRIED_PUMPKIN_SEED, 0.3f);
        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ItemRegistry.ROSEHIP, 0.5f);
        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ItemRegistry.CHERRY, 0.5f);
    }

    private static void registerLootModifications() {
        LootTableEvents.MODIFY.register((resourceManager, lootManager, id, tableBuilder, source) -> {
            if (id.equals(CHERRY_LEAVES_ID)) {
                tableBuilder.pool(noToolPool()
                    .with(ItemEntry.builder(ItemRegistry.CHERRY)
                        .conditionally(SurvivesExplosionLootCondition.builder())
                        .conditionally(TableBonusLootCondition.builder(Enchantments.FORTUNE,
                            new float[]{0.04f, 0.05f, 0.07f, 0.15f, 0.15f}))
                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 2.0f)))
                        .apply(ExplosionDecayLootFunction.builder())
                    ));
            } else if (id.equals(OAK_LEAVES_ID) || id.equals(DARK_OAK_LEAVES_ID)) {
                tableBuilder.pool(noToolPool()
                    .with(ItemEntry.builder(ItemRegistry.ACORN)
                        .conditionally(SurvivesExplosionLootCondition.builder())
                        .conditionally(TableBonusLootCondition.builder(Enchantments.FORTUNE,
                            new float[]{0.04f, 0.05f, 0.07f, 0.10f, 0.10f}))
                        .apply(ExplosionDecayLootFunction.builder())
                    ));
            } else if (id.equals(SPRUCE_LEAVES_ID)) {
                tableBuilder.pool(noToolPool()
                    .with(ItemEntry.builder(ItemRegistry.PINECONE)
                        .conditionally(SurvivesExplosionLootCondition.builder())
                        .conditionally(TableBonusLootCondition.builder(Enchantments.FORTUNE,
                            new float[]{0.03f, 0.04f, 0.05f, 0.08f, 0.08f}))
                        .apply(ExplosionDecayLootFunction.builder())
                    ));
            }
        });
    }

    private static LootPool.Builder noToolPool() {
        return LootPool.builder()
            .rolls(ConstantLootNumberProvider.create(1.0f))
            .conditionally(InvertedLootCondition.builder(
                AnyOfLootCondition.builder(
                    MatchToolLootCondition.builder(ItemPredicate.Builder.create().items(Items.SHEARS)),
                    MatchToolLootCondition.builder(ItemPredicate.Builder.create().enchantment(
                        new EnchantmentPredicate(Enchantments.SILK_TOUCH, NumberRange.IntRange.atLeast(1))
                    ))
                )
            ));
    }
}
