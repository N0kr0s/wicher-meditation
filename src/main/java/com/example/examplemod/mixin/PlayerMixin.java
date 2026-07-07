package com.example.examplemod.mixin;

import com.example.examplemod.magic.MeditationHandler;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import net.minecraft.world.InteractionResult;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;


@Mixin(Player.class)
public class PlayerMixin {



    /**
     * Блок атаки сущностей
     */
    @Inject(
            method = "attack",
            at = @At("HEAD"),
            cancellable = true
    )
    private void blockAttack(
            net.minecraft.world.entity.Entity target,
            CallbackInfoReturnable<Void> cir
    ) {


        Player player =
                (Player)(Object)this;


        if (player instanceof ServerPlayer serverPlayer) {


            if (MeditationHandler.isMeditating(serverPlayer)) {

                cir.cancel();

            }
        }
    }





    /**
     * Блок использования предметов
     */
    @Inject(
            method = "useItem",
            at = @At("HEAD"),
            cancellable = true
    )
    private void blockUseItem(
            ItemStack stack,
            InteractionHand hand,
            CallbackInfoReturnable<ItemStack> cir
    ) {


        Player player =
                (Player)(Object)this;


        if (player instanceof ServerPlayer serverPlayer) {


            if (MeditationHandler.isMeditating(serverPlayer)) {


                cir.setReturnValue(stack);

            }
        }
    }
}