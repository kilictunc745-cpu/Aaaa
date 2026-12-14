// DOSYA OTOMATIK URETILDI: tools/gen_assets.py
package com.tnc.animals.client;

import com.tnc.animals.TncAnimals;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraft.resources.ResourceLocation;

public class ModModels {
    public static final ModelLayerLocation CRAB = layer("crab");
    public static final ModelLayerLocation PENGUIN = layer("penguin");
    public static final ModelLayerLocation CAPYBARA = layer("capybara");
    public static final ModelLayerLocation RACCOON = layer("raccoon");
    public static final ModelLayerLocation BLOOM_COW = layer("bloom_cow");
    public static final ModelLayerLocation GLOWMOTH = layer("glowmoth");
    public static final ModelLayerLocation PEBBLE_TORTOISE = layer("pebble_tortoise");
    public static final ModelLayerLocation DUNE_MOLE = layer("dune_mole");
    public static final ModelLayerLocation MAGMA_NEWT = layer("magma_newt");
    public static final ModelLayerLocation SNOW_HARE = layer("snow_hare");

    private static ModelLayerLocation layer(String name) {
        return new ModelLayerLocation(new ResourceLocation(TncAnimals.MOD_ID, name), "main");
    }

    public static void register(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(CRAB, ModModels::build_crab);
        event.registerLayerDefinition(PENGUIN, ModModels::build_penguin);
        event.registerLayerDefinition(CAPYBARA, ModModels::build_capybara);
        event.registerLayerDefinition(RACCOON, ModModels::build_raccoon);
        event.registerLayerDefinition(BLOOM_COW, ModModels::build_bloom_cow);
        event.registerLayerDefinition(GLOWMOTH, ModModels::build_glowmoth);
        event.registerLayerDefinition(PEBBLE_TORTOISE, ModModels::build_pebble_tortoise);
        event.registerLayerDefinition(DUNE_MOLE, ModModels::build_dune_mole);
        event.registerLayerDefinition(MAGMA_NEWT, ModModels::build_magma_newt);
        event.registerLayerDefinition(SNOW_HARE, ModModels::build_snow_hare);
    }

    public static LayerDefinition build_crab() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-5F, -3F, -4F, 10F, 4F, 8F), PartPose.offset(0F, 21F, 0F));
        PartDefinition p_eye_r = root.addOrReplaceChild("eye_r", CubeListBuilder.create().texOffs(16, 12).addBox(0F, -2F, 0F, 1F, 2F, 1F), PartPose.offset(-3F, 18F, -3F));
        PartDefinition p_eye_l = root.addOrReplaceChild("eye_l", CubeListBuilder.create().texOffs(20, 12).addBox(0F, -2F, 0F, 1F, 2F, 1F), PartPose.offset(2F, 18F, -3F));
        PartDefinition p_claw_r = root.addOrReplaceChild("claw_r", CubeListBuilder.create().texOffs(36, 0).addBox(-3F, -1F, -5F, 3F, 3F, 5F), PartPose.offset(-4F, 20F, -3F));
        PartDefinition p_claw_l = root.addOrReplaceChild("claw_l", CubeListBuilder.create().texOffs(0, 12).addBox(0F, -1F, -5F, 3F, 3F, 5F), PartPose.offset(4F, 20F, -3F));
        PartDefinition p_cleg0 = root.addOrReplaceChild("cleg0", CubeListBuilder.create().texOffs(24, 12).addBox(-4F, 0F, 0F, 4F, 1F, 1F), PartPose.offsetAndRotation(-5F, 21F, -3F, 0F, 0F, -0.5F));
        PartDefinition p_cleg1 = root.addOrReplaceChild("cleg1", CubeListBuilder.create().texOffs(34, 12).addBox(-4F, 0F, 0F, 4F, 1F, 1F), PartPose.offsetAndRotation(-5F, 21F, 0F, 0F, 0F, -0.5F));
        PartDefinition p_cleg2 = root.addOrReplaceChild("cleg2", CubeListBuilder.create().texOffs(44, 12).addBox(-4F, 0F, 0F, 4F, 1F, 1F), PartPose.offsetAndRotation(-5F, 21F, 3F, 0F, 0F, -0.5F));
        PartDefinition p_cleg3 = root.addOrReplaceChild("cleg3", CubeListBuilder.create().texOffs(54, 12).addBox(0F, 0F, 0F, 4F, 1F, 1F), PartPose.offsetAndRotation(5F, 21F, -3F, 0F, 0F, 0.5F));
        PartDefinition p_cleg4 = root.addOrReplaceChild("cleg4", CubeListBuilder.create().texOffs(0, 20).addBox(0F, 0F, 0F, 4F, 1F, 1F), PartPose.offsetAndRotation(5F, 21F, 0F, 0F, 0F, 0.5F));
        PartDefinition p_cleg5 = root.addOrReplaceChild("cleg5", CubeListBuilder.create().texOffs(10, 20).addBox(0F, 0F, 0F, 4F, 1F, 1F), PartPose.offsetAndRotation(5F, 21F, 3F, 0F, 0F, 0.5F));
        return LayerDefinition.create(mesh, 64, 32);
    }

    public static LayerDefinition build_penguin() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-4F, -9F, -3F, 8F, 9F, 6F), PartPose.offset(0F, 21F, 0F));
        PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(28, 0).addBox(-3F, -5F, -3F, 6F, 5F, 6F), PartPose.offset(0F, 12F, 0F));
        PartDefinition p_leg0 = root.addOrReplaceChild("leg0", CubeListBuilder.create().texOffs(10, 15).addBox(-1F, 0F, -2F, 2F, 3F, 3F), PartPose.offset(-2F, 21F, 0F));
        PartDefinition p_leg1 = root.addOrReplaceChild("leg1", CubeListBuilder.create().texOffs(20, 15).addBox(-1F, 0F, -2F, 2F, 3F, 3F), PartPose.offset(2F, 21F, 0F));
        PartDefinition p_flipper_r = root.addOrReplaceChild("flipper_r", CubeListBuilder.create().texOffs(52, 0).addBox(-1F, 0F, -2F, 1F, 6F, 4F), PartPose.offset(-4F, 13F, 0F));
        PartDefinition p_flipper_l = root.addOrReplaceChild("flipper_l", CubeListBuilder.create().texOffs(0, 15).addBox(0F, 0F, -2F, 1F, 6F, 4F), PartPose.offset(4F, 13F, 0F));
        PartDefinition p_beak = p_head.addOrReplaceChild("beak", CubeListBuilder.create().texOffs(30, 15).addBox(-1F, 0F, -2F, 2F, 1F, 2F), PartPose.offset(0F, -2F, -3F));
        return LayerDefinition.create(mesh, 64, 32);
    }

    public static LayerDefinition build_capybara() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-4F, -4F, -7F, 8F, 8F, 14F), PartPose.offset(0F, 16F, 0F));
        PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 22).addBox(-3F, -3F, -6F, 6F, 6F, 6F), PartPose.offset(0F, 15F, -7F));
        PartDefinition p_leg0 = root.addOrReplaceChild("leg0", CubeListBuilder.create().texOffs(24, 22).addBox(-1F, 0F, -1F, 3F, 4F, 3F), PartPose.offset(-3F, 20F, -5F));
        PartDefinition p_leg1 = root.addOrReplaceChild("leg1", CubeListBuilder.create().texOffs(36, 22).addBox(-2F, 0F, -1F, 3F, 4F, 3F), PartPose.offset(3F, 20F, -5F));
        PartDefinition p_leg2 = root.addOrReplaceChild("leg2", CubeListBuilder.create().texOffs(48, 22).addBox(-1F, 0F, -1F, 3F, 4F, 3F), PartPose.offset(-3F, 20F, 5F));
        PartDefinition p_leg3 = root.addOrReplaceChild("leg3", CubeListBuilder.create().texOffs(0, 34).addBox(-2F, 0F, -1F, 3F, 4F, 3F), PartPose.offset(3F, 20F, 5F));
        PartDefinition p_snout = p_head.addOrReplaceChild("snout", CubeListBuilder.create().texOffs(12, 34).addBox(-2F, -1F, -3F, 4F, 3F, 3F), PartPose.offset(0F, 1F, -6F));
        PartDefinition p_ear_r = p_head.addOrReplaceChild("ear_r", CubeListBuilder.create().texOffs(26, 34).addBox(-1F, -2F, 0F, 1F, 2F, 1F), PartPose.offset(-2F, -3F, -1F));
        PartDefinition p_ear_l = p_head.addOrReplaceChild("ear_l", CubeListBuilder.create().texOffs(30, 34).addBox(0F, -2F, 0F, 1F, 2F, 1F), PartPose.offset(2F, -3F, -1F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    public static LayerDefinition build_raccoon() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-3F, -3F, -5F, 6F, 6F, 10F), PartPose.offset(0F, 18F, 0F));
        PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 16).addBox(-3F, -3F, -5F, 6F, 5F, 5F), PartPose.offset(0F, 16F, -5F));
        PartDefinition p_leg0 = root.addOrReplaceChild("leg0", CubeListBuilder.create().texOffs(22, 16).addBox(-1F, 0F, -1F, 2F, 4F, 2F), PartPose.offset(-2F, 20F, -3F));
        PartDefinition p_leg1 = root.addOrReplaceChild("leg1", CubeListBuilder.create().texOffs(30, 16).addBox(-1F, 0F, -1F, 2F, 4F, 2F), PartPose.offset(2F, 20F, -3F));
        PartDefinition p_leg2 = root.addOrReplaceChild("leg2", CubeListBuilder.create().texOffs(38, 16).addBox(-1F, 0F, -1F, 2F, 4F, 2F), PartPose.offset(-2F, 20F, 4F));
        PartDefinition p_leg3 = root.addOrReplaceChild("leg3", CubeListBuilder.create().texOffs(46, 16).addBox(-1F, 0F, -1F, 2F, 4F, 2F), PartPose.offset(2F, 20F, 4F));
        PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(32, 0).addBox(-2F, -2F, 0F, 4F, 4F, 8F), PartPose.offsetAndRotation(0F, 17F, 5F, 0.5F, 0F, 0F));
        PartDefinition p_snout = p_head.addOrReplaceChild("snout", CubeListBuilder.create().texOffs(54, 16).addBox(-1F, -1F, -3F, 2F, 2F, 3F), PartPose.offset(0F, 1F, -5F));
        PartDefinition p_ear_r = p_head.addOrReplaceChild("ear_r", CubeListBuilder.create().texOffs(0, 26).addBox(0F, -1F, 0F, 2F, 2F, 1F), PartPose.offset(-3F, -3F, -3F));
        PartDefinition p_ear_l = p_head.addOrReplaceChild("ear_l", CubeListBuilder.create().texOffs(6, 26).addBox(0F, -1F, 0F, 2F, 2F, 1F), PartPose.offset(1F, -3F, -3F));
        return LayerDefinition.create(mesh, 64, 32);
    }

    public static LayerDefinition build_bloom_cow() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-5F, -5F, -8F, 10F, 10F, 16F), PartPose.offset(0F, 10F, 0F));
        PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 26).addBox(-4F, -4F, -6F, 8F, 8F, 6F), PartPose.offset(0F, 8F, -8F));
        PartDefinition p_leg0 = root.addOrReplaceChild("leg0", CubeListBuilder.create().texOffs(28, 26).addBox(-1F, 0F, -1F, 3F, 9F, 3F), PartPose.offset(-4F, 15F, -6F));
        PartDefinition p_leg1 = root.addOrReplaceChild("leg1", CubeListBuilder.create().texOffs(40, 26).addBox(-2F, 0F, -1F, 3F, 9F, 3F), PartPose.offset(4F, 15F, -6F));
        PartDefinition p_leg2 = root.addOrReplaceChild("leg2", CubeListBuilder.create().texOffs(52, 26).addBox(-1F, 0F, -1F, 3F, 9F, 3F), PartPose.offset(-4F, 15F, 6F));
        PartDefinition p_leg3 = root.addOrReplaceChild("leg3", CubeListBuilder.create().texOffs(0, 40).addBox(-2F, 0F, -1F, 3F, 9F, 3F), PartPose.offset(4F, 15F, 6F));
        PartDefinition p_bloom1 = root.addOrReplaceChild("bloom1", CubeListBuilder.create().texOffs(12, 40).addBox(-1F, -3F, -1F, 3F, 3F, 3F), PartPose.offset(-2F, 5F, -3F));
        PartDefinition p_bloom2 = root.addOrReplaceChild("bloom2", CubeListBuilder.create().texOffs(24, 40).addBox(-1F, -3F, -1F, 3F, 3F, 3F), PartPose.offset(2F, 5F, 2F));
        PartDefinition p_bloom3 = root.addOrReplaceChild("bloom3", CubeListBuilder.create().texOffs(36, 40).addBox(-1F, -3F, -1F, 3F, 3F, 3F), PartPose.offset(-2F, 5F, 4F));
        PartDefinition p_muzzle = p_head.addOrReplaceChild("muzzle", CubeListBuilder.create().texOffs(48, 40).addBox(-3F, -1F, -1F, 6F, 3F, 1F), PartPose.offset(0F, 2F, -6F));
        PartDefinition p_horn_r = p_head.addOrReplaceChild("horn_r", CubeListBuilder.create().texOffs(0, 52).addBox(-1F, -2F, 0F, 1F, 2F, 1F), PartPose.offset(-4F, -4F, -3F));
        PartDefinition p_horn_l = p_head.addOrReplaceChild("horn_l", CubeListBuilder.create().texOffs(4, 52).addBox(0F, -2F, 0F, 1F, 2F, 1F), PartPose.offset(4F, -4F, -3F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    public static LayerDefinition build_glowmoth() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-2F, -3F, -4F, 4F, 4F, 8F), PartPose.offset(0F, 16F, 0F));
        PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(30, 12).addBox(-2F, -2F, -3F, 4F, 4F, 3F), PartPose.offset(0F, 14F, -4F));
        PartDefinition p_abdomen = root.addOrReplaceChild("abdomen", CubeListBuilder.create().texOffs(44, 12).addBox(-1F, -1F, 0F, 2F, 3F, 4F), PartPose.offset(0F, 16F, 4F));
        PartDefinition p_wing_r = root.addOrReplaceChild("wing_r", CubeListBuilder.create().texOffs(24, 0).addBox(-8F, 0F, -3F, 8F, 1F, 7F), PartPose.offset(-2F, 13F, 0F));
        PartDefinition p_wing_l = root.addOrReplaceChild("wing_l", CubeListBuilder.create().texOffs(0, 12).addBox(0F, 0F, -3F, 8F, 1F, 7F), PartPose.offset(2F, 13F, 0F));
        PartDefinition p_ant_r = p_head.addOrReplaceChild("ant_r", CubeListBuilder.create().texOffs(56, 12).addBox(0F, -3F, 0F, 1F, 3F, 1F), PartPose.offset(-2F, -2F, -2F));
        PartDefinition p_ant_l = p_head.addOrReplaceChild("ant_l", CubeListBuilder.create().texOffs(60, 12).addBox(0F, -3F, 0F, 1F, 3F, 1F), PartPose.offset(1F, -2F, -2F));
        return LayerDefinition.create(mesh, 64, 32);
    }

    public static LayerDefinition build_pebble_tortoise() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p_shell = root.addOrReplaceChild("shell", CubeListBuilder.create().texOffs(0, 0).addBox(-6F, -4F, -7F, 12F, 5F, 14F), PartPose.offset(0F, 18F, 0F));
        PartDefinition p_shell_top = root.addOrReplaceChild("shell_top", CubeListBuilder.create().texOffs(0, 19).addBox(-4F, -3F, -5F, 8F, 3F, 10F), PartPose.offset(0F, 14F, 0F));
        PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(36, 19).addBox(-2F, -2F, -4F, 4F, 4F, 4F), PartPose.offset(0F, 17F, -7F));
        PartDefinition p_leg0 = root.addOrReplaceChild("leg0", CubeListBuilder.create().texOffs(52, 19).addBox(-1F, 0F, -1F, 3F, 5F, 3F), PartPose.offset(-5F, 19F, -5F));
        PartDefinition p_leg1 = root.addOrReplaceChild("leg1", CubeListBuilder.create().texOffs(0, 32).addBox(-2F, 0F, -1F, 3F, 5F, 3F), PartPose.offset(5F, 19F, -5F));
        PartDefinition p_leg2 = root.addOrReplaceChild("leg2", CubeListBuilder.create().texOffs(12, 32).addBox(-1F, 0F, -1F, 3F, 5F, 3F), PartPose.offset(-5F, 19F, 5F));
        PartDefinition p_leg3 = root.addOrReplaceChild("leg3", CubeListBuilder.create().texOffs(24, 32).addBox(-2F, 0F, -1F, 3F, 5F, 3F), PartPose.offset(5F, 19F, 5F));
        PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(36, 32).addBox(-1F, -1F, 0F, 2F, 1F, 2F), PartPose.offset(0F, 19F, 7F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    public static LayerDefinition build_dune_mole() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-4F, -4F, -6F, 8F, 7F, 12F), PartPose.offset(0F, 18F, 0F));
        PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(40, 0).addBox(-3F, -3F, -5F, 6F, 6F, 5F), PartPose.offset(0F, 17F, -6F));
        PartDefinition p_leg0 = root.addOrReplaceChild("leg0", CubeListBuilder.create().texOffs(0, 19).addBox(-2F, 0F, -2F, 4F, 5F, 3F), PartPose.offset(-5F, 19F, -4F));
        PartDefinition p_leg1 = root.addOrReplaceChild("leg1", CubeListBuilder.create().texOffs(14, 19).addBox(-2F, 0F, -2F, 4F, 5F, 3F), PartPose.offset(5F, 19F, -4F));
        PartDefinition p_leg2 = root.addOrReplaceChild("leg2", CubeListBuilder.create().texOffs(40, 19).addBox(-1F, 0F, -1F, 2F, 4F, 2F), PartPose.offset(-2F, 20F, 5F));
        PartDefinition p_leg3 = root.addOrReplaceChild("leg3", CubeListBuilder.create().texOffs(48, 19).addBox(-1F, 0F, -1F, 2F, 4F, 2F), PartPose.offset(2F, 20F, 5F));
        PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 27).addBox(-1F, -1F, 0F, 2F, 1F, 3F), PartPose.offset(0F, 18F, 6F));
        PartDefinition p_snout = p_head.addOrReplaceChild("snout", CubeListBuilder.create().texOffs(28, 19).addBox(-1F, 0F, -4F, 2F, 2F, 4F), PartPose.offset(0F, 0F, -5F));
        return LayerDefinition.create(mesh, 64, 32);
    }

    public static LayerDefinition build_magma_newt() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-3F, -2F, -7F, 6F, 4F, 14F), PartPose.offset(0F, 20F, 0F));
        PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(28, 18).addBox(-3F, -2F, -5F, 6F, 4F, 5F), PartPose.offset(0F, 19F, -7F));
        PartDefinition p_leg0 = root.addOrReplaceChild("leg0", CubeListBuilder.create().texOffs(50, 18).addBox(-1F, 0F, -1F, 2F, 3F, 2F), PartPose.offset(-3F, 21F, -5F));
        PartDefinition p_leg1 = root.addOrReplaceChild("leg1", CubeListBuilder.create().texOffs(0, 30).addBox(-1F, 0F, -1F, 2F, 3F, 2F), PartPose.offset(3F, 21F, -5F));
        PartDefinition p_leg2 = root.addOrReplaceChild("leg2", CubeListBuilder.create().texOffs(8, 30).addBox(-1F, 0F, -1F, 2F, 3F, 2F), PartPose.offset(-3F, 21F, 5F));
        PartDefinition p_leg3 = root.addOrReplaceChild("leg3", CubeListBuilder.create().texOffs(16, 30).addBox(-1F, 0F, -1F, 2F, 3F, 2F), PartPose.offset(3F, 21F, 5F));
        PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 18).addBox(-2F, -1F, 0F, 4F, 2F, 10F), PartPose.offset(0F, 20F, 7F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    public static LayerDefinition build_snow_hare() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-3F, -3F, -5F, 6F, 6F, 10F), PartPose.offset(0F, 18F, 1F));
        PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(32, 0).addBox(-2F, -2F, -4F, 4F, 4F, 4F), PartPose.offset(0F, 16F, -4F));
        PartDefinition p_leg0 = root.addOrReplaceChild("leg0", CubeListBuilder.create().texOffs(20, 16).addBox(-1F, 0F, -1F, 2F, 4F, 2F), PartPose.offset(-2F, 20F, -3F));
        PartDefinition p_leg1 = root.addOrReplaceChild("leg1", CubeListBuilder.create().texOffs(28, 16).addBox(-1F, 0F, -1F, 2F, 4F, 2F), PartPose.offset(2F, 20F, -3F));
        PartDefinition p_leg2 = root.addOrReplaceChild("leg2", CubeListBuilder.create().texOffs(48, 0).addBox(-1F, 0F, -2F, 2F, 4F, 4F), PartPose.offset(-3F, 20F, 4F));
        PartDefinition p_leg3 = root.addOrReplaceChild("leg3", CubeListBuilder.create().texOffs(0, 16).addBox(-1F, 0F, -2F, 2F, 4F, 4F), PartPose.offset(3F, 20F, 4F));
        PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(36, 16).addBox(-1F, -1F, 0F, 2F, 2F, 2F), PartPose.offset(0F, 17F, 7F));
        PartDefinition p_nose = p_head.addOrReplaceChild("nose", CubeListBuilder.create().texOffs(44, 16).addBox(-1F, 0F, -1F, 2F, 1F, 1F), PartPose.offset(0F, 1F, -4F));
        PartDefinition p_ear_r = p_head.addOrReplaceChild("ear_r", CubeListBuilder.create().texOffs(12, 16).addBox(-1F, -5F, 0F, 1F, 5F, 1F), PartPose.offset(-1F, -2F, -2F));
        PartDefinition p_ear_l = p_head.addOrReplaceChild("ear_l", CubeListBuilder.create().texOffs(16, 16).addBox(0F, -5F, 0F, 1F, 5F, 1F), PartPose.offset(1F, -2F, -2F));
        return LayerDefinition.create(mesh, 64, 32);
    }
}
