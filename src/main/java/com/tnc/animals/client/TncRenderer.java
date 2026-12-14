package com.tnc.animals.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.tnc.animals.TncAnimals;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Mob;

public class TncRenderer<T extends Mob> extends MobRenderer<T, TncModel<T>> {
    private final ResourceLocation texture;

    public TncRenderer(EntityRendererProvider.Context context, String name, ModelLayerLocation layer, float shadowRadius) {
        super(context, new TncModel<T>(context.bakeLayer(layer)), shadowRadius);
        this.texture = new ResourceLocation(TncAnimals.MOD_ID, "textures/entity/" + name + ".png");
    }

    @Override
    public ResourceLocation getTextureLocation(T entity) {
        return this.texture;
    }

    @Override
    protected void scale(T entity, PoseStack poseStack, float partialTick) {
        if (entity.isBaby()) {
            poseStack.scale(0.5F, 0.5F, 0.5F);
        }
    }
}
