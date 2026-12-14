package com.tnc.animals;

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
import com.tnc.animals.registry.ModEntities;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Cow;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.RegistryObject;

/** Mod olay yolundaki ortak olaylar: nitelikler ve dogma kurallari. */
@Mod.EventBusSubscriber(modid = TncAnimals.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModEvents {
    @SubscribeEvent
    public static void attributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.CRAB.get(), CrabEntity.createAttributes().build());
        event.put(ModEntities.PENGUIN.get(), PenguinEntity.createAttributes().build());
        event.put(ModEntities.CAPYBARA.get(), CapybaraEntity.createAttributes().build());
        event.put(ModEntities.RACCOON.get(), RaccoonEntity.createAttributes().build());
        event.put(ModEntities.BLOOM_COW.get(), Cow.createAttributes().build());
        event.put(ModEntities.GLOWMOTH.get(), GlowmothEntity.createAttributes().build());
        event.put(ModEntities.PEBBLE_TORTOISE.get(), PebbleTortoiseEntity.createAttributes().build());
        event.put(ModEntities.DUNE_MOLE.get(), DuneMoleEntity.createAttributes().build());
        event.put(ModEntities.MAGMA_NEWT.get(), MagmaNewtEntity.createAttributes().build());
        event.put(ModEntities.SNOW_HARE.get(), SnowHareEntity.createAttributes().build());
    }

    @SubscribeEvent
    public static void spawnPlacements(SpawnPlacementRegisterEvent event) {
        // Yengec: kumda
        place(event, ModEntities.CRAB,
                (t, l, r, p, rnd) -> l.getBlockState(p.below()).is(BlockTags.SAND) && l.getRawBrightness(p, 0) > 8);
        // Penguen: kar, buz ve cimen
        place(event, ModEntities.PENGUIN,
                (t, l, r, p, rnd) -> Animal.checkAnimalSpawnRules(t, l, r, p, rnd)
                        || l.getBlockState(p.below()).is(BlockTags.ICE)
                        || l.getBlockState(p.below()).is(Blocks.SNOW_BLOCK));
        place(event, ModEntities.CAPYBARA, Animal::checkAnimalSpawnRules);
        place(event, ModEntities.RACCOON, Animal::checkAnimalSpawnRules);
        place(event, ModEntities.BLOOM_COW, Animal::checkAnimalSpawnRules);
        place(event, ModEntities.GLOWMOTH, Mob::checkMobSpawnRules);
        // Cakil kaplumbagasi: cimen, tas, cakil
        place(event, ModEntities.PEBBLE_TORTOISE,
                (t, l, r, p, rnd) -> Animal.checkAnimalSpawnRules(t, l, r, p, rnd)
                        || l.getBlockState(p.below()).is(Blocks.STONE)
                        || l.getBlockState(p.below()).is(Blocks.GRAVEL));
        place(event, ModEntities.DUNE_MOLE, Monster::checkMonsterSpawnRules);
        place(event, ModEntities.MAGMA_NEWT, Mob::checkMobSpawnRules);
        // Kar tavsani: kar, kum ve cimen (tavsan yuzeyleri)
        place(event, ModEntities.SNOW_HARE,
                (t, l, r, p, rnd) -> l.getBlockState(p.below()).is(BlockTags.RABBITS_SPAWNABLE_ON)
                        || l.getBlockState(p.below()).is(BlockTags.ICE));
    }

    private static <T extends Mob> void place(SpawnPlacementRegisterEvent event,
                                              RegistryObject<EntityType<T>> type,
                                              SpawnPlacements.SpawnPredicate<T> predicate) {
        event.register(type.get(), SpawnPlacements.Type.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, predicate,
                SpawnPlacementRegisterEvent.Operation.OR);
    }
}
