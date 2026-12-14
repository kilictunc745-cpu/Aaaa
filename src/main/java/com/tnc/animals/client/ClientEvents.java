package com.tnc.animals.client;

import com.tnc.animals.TncAnimals;
import com.tnc.animals.registry.ModEntities;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(modid = TncAnimals.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientEvents {
    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        ModModels.register(event);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        reg(event, ModEntities.CRAB, "crab", ModModels.CRAB, 0.4F);
        reg(event, ModEntities.PENGUIN, "penguin", ModModels.PENGUIN, 0.4F);
        reg(event, ModEntities.CAPYBARA, "capybara", ModModels.CAPYBARA, 0.6F);
        reg(event, ModEntities.RACCOON, "raccoon", ModModels.RACCOON, 0.4F);
        reg(event, ModEntities.BLOOM_COW, "bloom_cow", ModModels.BLOOM_COW, 0.7F);
        reg(event, ModEntities.GLOWMOTH, "glowmoth", ModModels.GLOWMOTH, 0.2F);
        reg(event, ModEntities.PEBBLE_TORTOISE, "pebble_tortoise", ModModels.PEBBLE_TORTOISE, 0.7F);
        reg(event, ModEntities.DUNE_MOLE, "dune_mole", ModModels.DUNE_MOLE, 0.5F);
        reg(event, ModEntities.MAGMA_NEWT, "magma_newt", ModModels.MAGMA_NEWT, 0.4F);
        reg(event, ModEntities.SNOW_HARE, "snow_hare", ModModels.SNOW_HARE, 0.3F);
    }

    private static <T extends Mob> void reg(EntityRenderersEvent.RegisterRenderers event,
                                            RegistryObject<EntityType<T>> type, String texture,
                                            ModelLayerLocation layer, float shadow) {
        event.registerEntityRenderer(type.get(), ctx -> new TncRenderer<T>(ctx, texture, layer, shadow));
    }
}
