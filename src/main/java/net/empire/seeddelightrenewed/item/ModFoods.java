package net.empire.seeddelightrenewed.item;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.FoodComponent;
import vectorwing.farmersdelight.common.registry.ModEffects;

public class ModFoods {

    public static final FoodComponent ACORN_KERNEL = new FoodComponent.Builder()
            .hunger(1).saturationModifier(0.1F).build();

    public static final FoodComponent PINE_NUT_KERNEL = new FoodComponent.Builder()
            .hunger(1).saturationModifier(0.1F).build();

    public static final FoodComponent FRIED_SUNFLOWER_SEED = new FoodComponent.Builder()
            .hunger(2).saturationModifier(0.1F).build();

    public static final FoodComponent DRIED_WATERMELON_SEED = new FoodComponent.Builder()
            .hunger(2).saturationModifier(0.1F).build();

    public static final FoodComponent DRIED_PUMPKIN_SEED = new FoodComponent.Builder()
            .hunger(2).saturationModifier(0.1F).build();

    public static final FoodComponent ROSEHIP = new FoodComponent.Builder()
            .hunger(4).saturationModifier(0.5F).build();

    public static final FoodComponent CHERRY = new FoodComponent.Builder()
            .hunger(4).saturationModifier(0.5F).build();


    public static final FoodComponent RAW_ACORN_NOODLE = new FoodComponent.Builder()
            .hunger(2).saturationModifier(0.3F)
            .statusEffect(new StatusEffectInstance(StatusEffects.HUNGER, 600, 0), 0.3F)
            .build();

    public static final FoodComponent ROSEHIP_TEA = new FoodComponent.Builder()
            .hunger(0).saturationModifier(0.0F)
            .statusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 200, 0), 1.0F)
            .alwaysEdible().build();

    public static final FoodComponent CHERRY_WINE = new FoodComponent.Builder()
            .hunger(0).saturationModifier(0.0F)
            .statusEffect(new StatusEffectInstance(StatusEffects.HASTE, 1800, 0), 1.0F)
            .alwaysEdible().build();

    public static final FoodComponent PINE_NEEDLE_WINE = new FoodComponent.Builder()
            .hunger(0).saturationModifier(0.0F)
            .statusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 1800, 0), 1.0F)
            .alwaysEdible().build();

    public static final FoodComponent ROSEHIP_JAM_SANDWICH = new FoodComponent.Builder()
            .hunger(7).saturationModifier(0.6F).build();

    public static final FoodComponent CHERRY_JAM_SANDWICH = new FoodComponent.Builder()
            .hunger(7).saturationModifier(0.6F).build();

    public static final FoodComponent SUNFLOWER_SEED_CRISP = new FoodComponent.Builder()
            .hunger(4).saturationModifier(0.8F).build();

    public static final FoodComponent SUNFLOWER_SEED_TOAST = new FoodComponent.Builder()
            .hunger(5).saturationModifier(0.6F).build();

    public static final FoodComponent SEED_ROSEHIP_PIE = new FoodComponent.Builder()
            .hunger(6).saturationModifier(0.5F).build();

    public static final FoodComponent ROASTED_BEEF_WITH_SEED = new FoodComponent.Builder()
            .hunger(10).saturationModifier(0.6F)
            .statusEffect(new StatusEffectInstance((StatusEffect) ModEffects.NOURISHMENT.get(), 3600, 0), 1.0F)
            .build();

    public static final FoodComponent ACORN_TOFU = new FoodComponent.Builder()
            .hunger(5).saturationModifier(0.6F).build();

    public static final FoodComponent STIR_FRIED_CABBAGE_WITH_ACORN = new FoodComponent.Builder()
            .hunger(7).saturationModifier(0.6F)
            .statusEffect(new StatusEffectInstance((StatusEffect) ModEffects.NOURISHMENT.get(), 1200, 0), 1.0F)
            .build();

    public static final FoodComponent ACORN_BREAD = new FoodComponent.Builder()
            .hunger(6).saturationModifier(0.5F).build();

    public static final FoodComponent PINENUT_GRUEL = new FoodComponent.Builder()
            .hunger(7).saturationModifier(0.6F).build();

    public static final FoodComponent PINENUT_CAKE = new FoodComponent.Builder()
            .hunger(4).saturationModifier(0.6F).build();

    public static final FoodComponent SEED_TART = new FoodComponent.Builder()
            .hunger(5).saturationModifier(0.6F).build();

    public static final FoodComponent PINENUT_WITH_MEATBALLS = new FoodComponent.Builder()
            .hunger(12).saturationModifier(0.8F)
            .statusEffect(new StatusEffectInstance((StatusEffect) ModEffects.NOURISHMENT.get(), 3600, 0), 1.0F)
            .build();

    public static final FoodComponent ROSE_COOKIE = new FoodComponent.Builder()
            .hunger(4).saturationModifier(0.6F).build();

    public static final FoodComponent ROSEHIP_CAKE = new FoodComponent.Builder()
            .hunger(5).saturationModifier(0.6F).build();

    public static final FoodComponent CHERRY_ICE_CREAM = new FoodComponent.Builder()
            .hunger(6).saturationModifier(0.8F)
            .statusEffect(new StatusEffectInstance(StatusEffects.HASTE, 1200, 0), 1.0F)
            .statusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 600, 0), 1.0F)
            .build();

    public static final FoodComponent CHERRY_PORK = new FoodComponent.Builder()
            .hunger(12).saturationModifier(0.8F)
            .statusEffect(new StatusEffectInstance((StatusEffect) ModEffects.NOURISHMENT.get(), 3600, 0), 1.0F)
            .build();

    public static final FoodComponent MILK_CHERRY_MOUSS = new FoodComponent.Builder()
            .hunger(6).saturationModifier(0.6F)
            .statusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 600, 0), 1.0F)
            .build();

    public static final FoodComponent ROSEHIP_PIE_SLICE = new FoodComponent.Builder()
            .hunger(1).saturationModifier(0.2F).build();

    public static final FoodComponent ACORN_PASTA_WITH_MEATBALLS = new FoodComponent.Builder()
            .hunger(12).saturationModifier(0.8F)
            .statusEffect(new StatusEffectInstance((StatusEffect) ModEffects.NOURISHMENT.get(), 3600, 0), 1.0F)
            .build();

    public static final FoodComponent ACORN_PASTA_WITH_MUTTON_CHOP = new FoodComponent.Builder()
            .hunger(12).saturationModifier(0.8F)
            .statusEffect(new StatusEffectInstance((StatusEffect) ModEffects.NOURISHMENT.get(), 3600, 0), 1.0F)
            .build();
}
