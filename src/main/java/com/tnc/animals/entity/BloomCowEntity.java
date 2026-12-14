package com.tnc.animals.entity;

import com.tnc.animals.registry.ModEntities;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Cow;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/** Cicek inek: sirtinda cicekler biten inek. Makasla cicek toplanir. */
public class BloomCowEntity extends Cow {
    private int shearCooldown = 0;

    public BloomCowEntity(EntityType<? extends Cow> type, Level level) {
        super(type, level);
    }

    @Override
    public Cow getBreedOffspring(ServerLevel level, AgeableMob partner) {
        return ModEntities.BLOOM_COW.get().create(level);
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (this.shearCooldown > 0) {
            this.shearCooldown--;
        }
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (stack.is(Items.SHEARS) && !this.isBaby() && this.shearCooldown <= 0) {
            if (!this.level().isClientSide) {
                var flowers = new net.minecraft.world.item.Item[]{
                        Items.DANDELION, Items.POPPY, Items.CORNFLOWER, Items.OXEYE_DAISY};
                var flower = flowers[this.random.nextInt(flowers.length)];
                this.spawnAtLocation(new ItemStack(flower, 1 + this.random.nextInt(2)), 1.0F);
                stack.hurtAndBreak(1, player, p -> p.broadcastBreakEvent(hand));
                this.level().playSound(null, this.getX(), this.getY(), this.getZ(),
                        SoundEvents.SHEEP_SHEAR, SoundSource.PLAYERS, 1.0F, 1.0F);
                this.shearCooldown = 2400;
            }
            return InteractionResult.sidedSuccess(this.level().isClientSide);
        }
        return super.mobInteract(player, hand);
    }
}
