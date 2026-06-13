package net.empire.seeddelightrenewed.registry;

import net.empire.seeddelightrenewed.SeedDelightRenewed;
import net.empire.seeddelightrenewed.item.ModFoods;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import vectorwing.farmersdelight.common.item.ConsumableItem;
import vectorwing.farmersdelight.common.item.DrinkableItem;

import java.util.LinkedHashSet;

public class ItemRegistry {

    public static final LinkedHashSet<Item> CREATIVE_TAB_ITEMS = new LinkedHashSet<>();

    // Simple food item settings
    private static Item.Settings basic() {
        return new Item.Settings();
    }

    private static Item.Settings food(net.minecraft.item.FoodComponent food) {
        return new Item.Settings().food(food);
    }

    private static Item.Settings bowlFood(net.minecraft.item.FoodComponent food) {
        return new Item.Settings().food(food).recipeRemainder(Items.BOWL).maxCount(16);
    }

    private static Item.Settings drinkSettings() {
        return new Item.Settings().recipeRemainder(Items.GLASS_BOTTLE).maxCount(16);
    }

    private static Item tab(Item item) {
        CREATIVE_TAB_ITEMS.add(item);
        return item;
    }

    // Raw ingredients
    public static Item ACORN;
    public static Item ACORN_KERNEL;
    public static Item PINECONE;
    public static Item PINE_NUT_KERNEL;
    public static Item SUNFLOWER_SEED;
    public static Item FRIED_SUNFLOWER_SEED;
    public static Item DRIED_WATERMELON_SEED;
    public static Item DRIED_PUMPKIN_SEED;
    public static Item ROSEHIP;
    public static Item CHERRY;
    public static Item RAW_ACORN_NOODLE;
    public static Item ACORN_PASTA_WITH_MEATBALLS;
    public static Item ACORN_PASTA_WITH_MUTTON_CHOP;

    // Jars
    public static Item CHERRY_JAM_JAR;
    public static Item ROSEHIP_JAM_JAR;

    // Drinks
    public static Item ROSEHIP_TEA;
    public static Item CHERRY_WINE;
    public static Item PINE_NEEDLE_WINE;

    // Foods
    public static Item ROSEHIP_JAM_SANDWICH;
    public static Item CHERRY_JAM_SANDWICH;
    public static Item SUNFLOWER_SEED_CRISP;
    public static Item SUNFLOWER_SEED_TOAST;
    public static Item SEED_ROSEHIP_PIE;
    public static Item ROASTED_BEEF_WITH_SEED;
    public static Item ACORN_TOFU;
    public static Item STIR_FRIED_CABBAGE_WITH_ACORN;
    public static Item ACORN_BREAD;
    public static Item PINENUT_GRUEL;
    public static Item PINENUT_CAKE;
    public static Item SEED_TART;
    public static Item PINENUT_WITH_MEATBALLS;
    public static Item ROSE_COOKIE;
    public static Item ROSEHIP_CAKE;
    public static Item CHERRY_ICE_CREAM;
    public static Item CHERRY_PORK;
    public static Item MILK_CHERRY_MOUSS;

    // Pie
    public static Item ROSEHIP_PIE_SLICE;
    public static Item ROSEHIP_PIE;

    // Block items
    public static Item ACORN_BAG;
    public static Item PINECONE_BAG;
    public static Item CHERRY_CRATE;
    public static Item ROSEHIP_CRATE;

    public static void init() {
        ACORN = reg("acorn", tab(new Item(basic())));
        ACORN_KERNEL = reg("acorn_kernel", tab(new ConsumableItem(food(ModFoods.ACORN_KERNEL))));
        PINECONE = reg("pinecone", tab(new Item(basic())));
        PINE_NUT_KERNEL = reg("pine_nut_kernel", tab(new ConsumableItem(food(ModFoods.PINE_NUT_KERNEL))));
        SUNFLOWER_SEED = reg("sunflower_seed", tab(new Item(basic())));
        FRIED_SUNFLOWER_SEED = reg("fried_sunflower_seed", tab(new ConsumableItem(food(ModFoods.FRIED_SUNFLOWER_SEED))));
        DRIED_WATERMELON_SEED = reg("dried_watermelon_seed", tab(new ConsumableItem(food(ModFoods.DRIED_WATERMELON_SEED))));
        DRIED_PUMPKIN_SEED = reg("dried_pumpkin_seed", tab(new ConsumableItem(food(ModFoods.DRIED_PUMPKIN_SEED))));
        ROSEHIP = reg("rosehip", tab(new ConsumableItem(food(ModFoods.ROSEHIP))));
        CHERRY = reg("cherry", tab(new ConsumableItem(food(ModFoods.CHERRY))));
        RAW_ACORN_NOODLE = reg("raw_acorn_noodle", tab(new ConsumableItem(food(ModFoods.RAW_ACORN_NOODLE))));
        ACORN_PASTA_WITH_MEATBALLS = reg("acorn_pasta_with_meatballs", tab(new ConsumableItem(bowlFood(ModFoods.ACORN_PASTA_WITH_MEATBALLS), true)));
        ACORN_PASTA_WITH_MUTTON_CHOP = reg("acorn_pasta_with_mutton_chop", tab(new ConsumableItem(bowlFood(ModFoods.ACORN_PASTA_WITH_MUTTON_CHOP), true)));

        CHERRY_JAM_JAR = reg("cherry_jam_jar", tab(new Item(basic().recipeRemainder(Items.GLASS_BOTTLE))));
        ROSEHIP_JAM_JAR = reg("rosehip_jam_jar", tab(new Item(basic().recipeRemainder(Items.GLASS_BOTTLE))));

        ROSEHIP_TEA = reg("rosehip_tea", tab(new DrinkableItem(drinkSettings().food(ModFoods.ROSEHIP_TEA), true, false)));
        CHERRY_WINE = reg("cherry_wine", tab(new DrinkableItem(drinkSettings().food(ModFoods.CHERRY_WINE), true, false)));
        PINE_NEEDLE_WINE = reg("pine_needle_wine", tab(new DrinkableItem(drinkSettings().food(ModFoods.PINE_NEEDLE_WINE), true, false)));

        ROSEHIP_JAM_SANDWICH = reg("rosehip_jam_sandwich", tab(new ConsumableItem(food(ModFoods.ROSEHIP_JAM_SANDWICH))));
        CHERRY_JAM_SANDWICH = reg("cherry_jam_sandwich", tab(new ConsumableItem(food(ModFoods.CHERRY_JAM_SANDWICH))));
        SUNFLOWER_SEED_CRISP = reg("sunflower_seed_crisp", tab(new ConsumableItem(food(ModFoods.SUNFLOWER_SEED_CRISP))));
        SUNFLOWER_SEED_TOAST = reg("sunflower_seed_toast", tab(new ConsumableItem(food(ModFoods.SUNFLOWER_SEED_TOAST))));
        SEED_ROSEHIP_PIE = reg("seed_rosehip_pie", tab(new ConsumableItem(food(ModFoods.SEED_ROSEHIP_PIE))));
        ROASTED_BEEF_WITH_SEED = reg("roasted_beef_with_seed", tab(new ConsumableItem(bowlFood(ModFoods.ROASTED_BEEF_WITH_SEED), true)));
        ACORN_TOFU = reg("acorn_tofu", tab(new ConsumableItem(food(ModFoods.ACORN_TOFU))));
        STIR_FRIED_CABBAGE_WITH_ACORN = reg("stir_fried_cabbage_with_acorn", tab(new ConsumableItem(bowlFood(ModFoods.STIR_FRIED_CABBAGE_WITH_ACORN), true)));
        ACORN_BREAD = reg("acorn_bread", tab(new ConsumableItem(food(ModFoods.ACORN_BREAD))));
        PINENUT_GRUEL = reg("pinenut_gruel", tab(new ConsumableItem(food(ModFoods.PINENUT_GRUEL))));
        PINENUT_CAKE = reg("pinenut_cake", tab(new ConsumableItem(food(ModFoods.PINENUT_CAKE))));
        SEED_TART = reg("seed_tart", tab(new ConsumableItem(food(ModFoods.SEED_TART))));
        PINENUT_WITH_MEATBALLS = reg("pinenut_with_meatballs", tab(new ConsumableItem(bowlFood(ModFoods.PINENUT_WITH_MEATBALLS), true)));
        ROSE_COOKIE = reg("rose_cookie", tab(new ConsumableItem(food(ModFoods.ROSE_COOKIE))));
        ROSEHIP_CAKE = reg("rosehip_cake", tab(new ConsumableItem(food(ModFoods.ROSEHIP_CAKE))));
        CHERRY_ICE_CREAM = reg("cherry_ice_cream", tab(new ConsumableItem(food(ModFoods.CHERRY_ICE_CREAM), true)));
        CHERRY_PORK = reg("cherry_pork", tab(new ConsumableItem(bowlFood(ModFoods.CHERRY_PORK), true)));
        MILK_CHERRY_MOUSS = reg("milk_cherry_mouss", tab(new ConsumableItem(food(ModFoods.MILK_CHERRY_MOUSS), true)));

        ROSEHIP_PIE_SLICE = reg("rosehip_pie_slice", tab(new ConsumableItem(food(ModFoods.ROSEHIP_PIE_SLICE))));
        ROSEHIP_PIE = reg("rosehip_pie", tab(new BlockItem(BlockRegistry.ROSEHIP_PIE, basic())));

        ACORN_BAG = reg("acorn_bag", tab(new BlockItem(BlockRegistry.ACORN_BAG, basic())));
        PINECONE_BAG = reg("pinecone_bag", tab(new BlockItem(BlockRegistry.PINECONE_BAG, basic())));
        CHERRY_CRATE = reg("cherry_crate", tab(new BlockItem(BlockRegistry.CHERRY_CRATE, basic())));
        ROSEHIP_CRATE = reg("rosehip_crate", tab(new BlockItem(BlockRegistry.ROSEHIP_CRATE, basic())));
    }

    private static Item reg(String name, Item item) {
        return Registry.register(Registries.ITEM, new Identifier(SeedDelightRenewed.MOD_ID, name), item);
    }
}
