package com.tnc.animals.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

import java.util.ArrayList;
import java.util.List;

/**
 * Tum mobler icin ortak model. Parcalari ismine gore bulur ve animasyonlar:
 * head, tail, leg0..leg3 (yuruyus), cleg0..cleg5 (yengec bacaklari),
 * claw_l/claw_r, wing_l/wing_r (kanat cirpma), flipper_l/flipper_r (penguen).
 * Olmayan parcalar atlanir.
 */
public class TncModel<T extends Entity> extends EntityModel<T> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart tail;
    private final ModelPart wingL;
    private final ModelPart wingR;
    private final ModelPart flipperL;
    private final ModelPart flipperR;
    private final ModelPart clawL;
    private final ModelPart clawR;
    private final ModelPart[] legs;
    private final ModelPart[] crabLegs;
    private final float[] crabLegBase;

    public TncModel(ModelPart root) {
        this.root = root;
        this.head = find(root, "head");
        this.body = find(root, "body");
        this.tail = find(root, "tail");
        this.wingL = find(root, "wing_l");
        this.wingR = find(root, "wing_r");
        this.flipperL = find(root, "flipper_l");
        this.flipperR = find(root, "flipper_r");
        this.clawL = find(root, "claw_l");
        this.clawR = find(root, "claw_r");

        List<ModelPart> legList = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            ModelPart leg = find(root, "leg" + i);
            if (leg != null) {
                legList.add(leg);
            }
        }
        this.legs = legList.toArray(new ModelPart[0]);

        List<ModelPart> crabList = new ArrayList<>();
        for (int i = 0; i < 6; i++) {
            ModelPart leg = find(root, "cleg" + i);
            if (leg != null) {
                crabList.add(leg);
            }
        }
        this.crabLegs = crabList.toArray(new ModelPart[0]);
        this.crabLegBase = new float[this.crabLegs.length];
        for (int i = 0; i < this.crabLegs.length; i++) {
            this.crabLegBase[i] = this.crabLegs[i].zRot;
        }
    }

    private static ModelPart find(ModelPart root, String name) {
        return root.hasChild(name) ? root.getChild(name) : null;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks,
                          float netHeadYaw, float headPitch) {
        float degToRad = (float) Math.PI / 180.0F;
        float swing = limbSwing * 0.6662F;

        if (this.head != null) {
            this.head.yRot = netHeadYaw * degToRad;
            this.head.xRot = headPitch * degToRad;
        }

        // Yuruyus: capraz bacak cifti
        for (int i = 0; i < this.legs.length; i++) {
            float dir = (i == 0 || i == 3) ? 1.0F : -1.0F;
            this.legs[i].xRot = Mth.cos(swing) * 1.4F * limbSwingAmount * dir;
        }

        // Yengec bacaklari: yana dogru kivrilma
        for (int i = 0; i < this.crabLegs.length; i++) {
            float side = i < 3 ? -1.0F : 1.0F;
            float phase = (i % 3) * 1.2F;
            this.crabLegs[i].zRot = this.crabLegBase[i] + side * Mth.cos(limbSwing * 1.2F + phase) * 0.4F * limbSwingAmount;
        }

        if (this.clawL != null && this.clawR != null) {
            this.clawL.xRot = Mth.cos(ageInTicks * 0.15F) * 0.15F;
            this.clawR.xRot = Mth.cos(ageInTicks * 0.15F + 1.5F) * 0.15F;
        }

        if (this.tail != null) {
            this.tail.yRot = Mth.cos(swing) * 0.4F * limbSwingAmount + Mth.sin(ageInTicks * 0.1F) * 0.06F;
        }

        // Kanatlar (guve): hizli cirpma + hafif yukari asagi suzulme
        if (this.wingL != null && this.wingR != null) {
            float flap = Mth.cos(ageInTicks * 1.3F) * 0.7F;
            this.wingL.zRot = -0.3F + flap;
            this.wingR.zRot = 0.3F - flap;
            this.root.y = Mth.sin(ageInTicks * 0.15F) * 1.5F;
        }

        // Penguen: kollar yurudukce sallanir, govde hafif yalpalar
        if (this.flipperL != null && this.flipperR != null) {
            float flipper = -0.1F - Mth.cos(swing) * 0.5F * limbSwingAmount;
            this.flipperL.zRot = flipper;
            this.flipperR.zRot = -flipper;
            if (this.body != null) {
                this.body.zRot = Mth.cos(swing) * 0.1F * limbSwingAmount;
            }
        }
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay,
                               float red, float green, float blue, float alpha) {
        this.root.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
