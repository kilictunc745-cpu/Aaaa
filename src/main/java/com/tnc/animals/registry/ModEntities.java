package com.tnc.animals.registry;

import com.tnc.animals.TncAnimals;
import com.tnc.animals.entity.BloomCowEntity;
import com.tnc.animals.entity.CapybaraEntity;
import com.tnc.animals.entity.CrabEntity;
import com.tnc.animals.entity.DuneMoleEntity;
import com.tnc.animals.entity.GlowmothEntity;
import com.tnc.animals.entity.MagmaNewtEntity;
import com.tnc.animals.entity.PebbleTortoiseEntity;
import com.tnc.animals.entity.PenguinEntity;
import com.tnc.animals.entity.RaccoonEntity;
import com.tnc.animals.entity.SnowHareEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, TncAnimals.MOD_ID);

    public static final RegistryObject<EntityType<CrabEntity>> CRAB =
            register("crab", CrabEntity::new, MobCategory.CREATURE, 0.8F, 0.5F, false);
    public static final RegistryObject<EntityType<PenguinEntity>> PENGUIN =
            register("penguin", PenguinEntity::new, MobCategory.CREATURE, 0.6F, 1.0F, false);
    public static final RegistryObject<EntityType<CapybaraEntity>> CAPYBARA =
            register("capybara", CapybaraEntity::new, MobCategory.CREATURE, 0.9F, 0.9F, false);
    public static final RegistryObject<EntityType<RaccoonEntity>> RACCOON =
            register("raccoon", RaccoonEntity::new, MobCategory.CREATURE, 0.7F, 0.7F, false);
    public static final RegistryObject<EntityType<BloomCowEntity>> BLOOM_COW =
            register("bloom_cow", BloomCowEntity::new, MobCategory.CREATURE, 0.9F, 1.4F, false);
    public static final RegistryObject<EntityType<GlowmothEntity>> GLOWMOTH =
            register("glowmoth", GlowmothEntity::new, MobCategory.CREATURE, 0.6F, 0.5F, false);
    public static final RegistryObject<EntityType<PebbleTortoiseEntity>> PEBBLE_TORTOISE =
            register("pebble_tortoise", PebbleTortoiseEntity::new, MobCategory.CREATURE, 1.0F, 0.7F, false);
    public static final RegistryObject<EntityType<DuneMoleEntity>> DUNE_MOLE =
            register("dune_mole", DuneMoleEntity::new, MobCategory.MONSTER, 0.8F, 0.7F, false);
    public static final RegistryObject<EntityType<MagmaNewtEntity>> MAGMA_NEWT =
            register("magma_newt", MagmaNewtEntity::new, MobCategory.CREATURE, 0.7F, 0.5F, true);
    public static final RegistryObject<EntityType<SnowHareEntity>> SNOW_HARE =
            register("snow_hare", SnowHareEntity::new, MobCategory.CREATURE, 0.5F, 0.6F, false);

    private static <T extends Entity> RegistryObject<EntityType<T>> register(
            String name, EntityType.EntityFactory<T> factory, MobCategory category,
            float width, float height, boolean fireImmune) {
        return ENTITIES.register(name, () -> {
            EntityType.Builder<T> builder = EntityType.Builder.of(factory, category)
                    .sized(width, height)
                    .clientTrackingRange(8);
            if (fireImmune) {
                builder.fireImmune();
            }
            return builder.build(TncAnimals.MOD_ID + ":" + name);
        });
    }
}
