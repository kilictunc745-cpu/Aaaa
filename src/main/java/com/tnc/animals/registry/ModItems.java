package com.tnc.animals.registry;

import com.tnc.animals.TncAnimals;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, TncAnimals.MOD_ID);

    // Malzemeler
    public static final RegistryObject<Item> CRAB_CLAW = simple("crab_claw");
    public static final RegistryObject<Item> COOKED_CRAB_CLAW = ITEMS.register("cooked_crab_claw",
            () -> new Item(new Item.Properties().food(
                    new FoodProperties.Builder().nutrition(6).saturationMod(0.8F).meat().build())));
    public static final RegistryObject<Item> PENGUIN_FEATHER = simple("penguin_feather");
    public static final RegistryObject<Item> RACCOON_TAIL = simple("raccoon_tail");
    public static final RegistryObject<Item> GLOW_DUST = simple("glow_dust");
    public static final RegistryObject<Item> PEBBLE_SHARD = simple("pebble_shard");
    public static final RegistryObject<Item> MOLE_CLAW = simple("mole_claw");
    public static final RegistryObject<Item> MAGMA_SCALE = simple("magma_scale");
    public static final RegistryObject<Item> HARE_FOOT = simple("hare_foot");
    public static final RegistryObject<Item> CAPYBARA_FUR = simple("capybara_fur");

    // Spawn yumurtalari (renkler: arka plan, benek)
    public static final RegistryObject<Item> CRAB_SPAWN_EGG = ITEMS.register("crab_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.CRAB, 0xC8462D, 0xE8B58A, new Item.Properties()));
    public static final RegistryObject<Item> PENGUIN_SPAWN_EGG = ITEMS.register("penguin_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.PENGUIN, 0x1F2430, 0xEEF0F4, new Item.Properties()));
    public static final RegistryObject<Item> CAPYBARA_SPAWN_EGG = ITEMS.register("capybara_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.CAPYBARA, 0x8B6B4A, 0x3B2A20, new Item.Properties()));
    public static final RegistryObject<Item> RACCOON_SPAWN_EGG = ITEMS.register("raccoon_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.RACCOON, 0x78787F, 0x232328, new Item.Properties()));
    public static final RegistryObject<Item> BLOOM_COW_SPAWN_EGG = ITEMS.register("bloom_cow_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.BLOOM_COW, 0xF0ECE4, 0xDC323C, new Item.Properties()));
    public static final RegistryObject<Item> GLOWMOTH_SPAWN_EGG = ITEMS.register("glowmoth_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.GLOWMOTH, 0xBECD6E, 0xFFF56E, new Item.Properties()));
    public static final RegistryObject<Item> PEBBLE_TORTOISE_SPAWN_EGG = ITEMS.register("pebble_tortoise_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.PEBBLE_TORTOISE, 0x7A766F, 0x6E9654, new Item.Properties()));
    public static final RegistryObject<Item> DUNE_MOLE_SPAWN_EGG = ITEMS.register("dune_mole_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.DUNE_MOLE, 0x9A7B55, 0xD98E8E, new Item.Properties()));
    public static final RegistryObject<Item> MAGMA_NEWT_SPAWN_EGG = ITEMS.register("magma_newt_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.MAGMA_NEWT, 0x2D2523, 0xFF6A1A, new Item.Properties()));
    public static final RegistryObject<Item> SNOW_HARE_SPAWN_EGG = ITEMS.register("snow_hare_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.SNOW_HARE, 0xF3F6FA, 0x4A4F57, new Item.Properties()));

    private static RegistryObject<Item> simple(String name) {
        return ITEMS.register(name, () -> new Item(new Item.Properties()));
    }
}
