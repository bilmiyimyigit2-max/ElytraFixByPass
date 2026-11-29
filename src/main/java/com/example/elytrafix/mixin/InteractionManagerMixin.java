package com.example.elytrafix.mixin;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerInteractionManager.class)
public abstract class InteractionManagerMixin {

    @Shadow
    public abstract ActionResult interactItem(PlayerEntity player, Hand hand);

    @Inject(method = "interactBlock", at = @At("HEAD"), cancellable = true)
    private void elytrafix$useRocketInAir(ClientPlayerEntity player, Hand hand,
                                          BlockHitResult hit,
                                          CallbackInfoReturnable<ActionResult> cir) {
        ItemStack stack = player.getStackInHand(hand);
        if (player.isFallFlying() && stack.isOf(Items.FIREWORK_ROCKET)) {
            cir.setReturnValue(this.interactItem(player, hand));
        }
    }
}
