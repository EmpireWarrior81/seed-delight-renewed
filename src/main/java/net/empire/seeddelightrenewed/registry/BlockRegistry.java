package net.empire.seeddelightrenewed.registry;

import net.empire.seeddelightrenewed.SeedDelightRenewed;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import vectorwing.farmersdelight.common.block.PieBlock;

public class BlockRegistry {

    public static Block ROSEHIP_PIE;
    public static Block ACORN_BAG;
    public static Block PINECONE_BAG;
    public static Block CHERRY_CRATE;
    public static Block ROSEHIP_CRATE;

    public static void init() {
        ROSEHIP_PIE = Registry.register(Registries.BLOCK,
                new Identifier(SeedDelightRenewed.MOD_ID, "rosehip_pie"),
                new PieBlock(AbstractBlock.Settings.copy(Blocks.CAKE), () -> ItemRegistry.ROSEHIP_PIE_SLICE));

        ACORN_BAG = Registry.register(Registries.BLOCK,
                new Identifier(SeedDelightRenewed.MOD_ID, "acorn_bag"),
                new Block(AbstractBlock.Settings.create()
                        .strength(0.5F).sounds(BlockSoundGroup.WOOL)));

        PINECONE_BAG = Registry.register(Registries.BLOCK,
                new Identifier(SeedDelightRenewed.MOD_ID, "pinecone_bag"),
                new Block(AbstractBlock.Settings.create()
                        .strength(0.5F).sounds(BlockSoundGroup.WOOL)));

        CHERRY_CRATE = Registry.register(Registries.BLOCK,
                new Identifier(SeedDelightRenewed.MOD_ID, "cherry_crate"),
                new Block(AbstractBlock.Settings.copy(Blocks.OAK_PLANKS)
                        .strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD)));

        ROSEHIP_CRATE = Registry.register(Registries.BLOCK,
                new Identifier(SeedDelightRenewed.MOD_ID, "rosehip_crate"),
                new Block(AbstractBlock.Settings.copy(Blocks.OAK_PLANKS)
                        .strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD)));
    }
}
