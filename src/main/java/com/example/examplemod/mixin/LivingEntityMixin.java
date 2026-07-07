package com.example.examplemod.mixin;

import com.example.examplemod.magic.MeditationHandler;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;


@Mixin(LivingEntity.class)
public class LivingEntityMixin {


    /**
     * Блок движения
     */
    @Inject(
            method = "travel",
            at = @At("HEAD"),
            cancellable = true
    )
    private void stopMovement(
            Vec3 movement,
            CallbackInfo ci
    ) {


        LivingEntity entity =
                (LivingEntity)(Object)this;


        if (entity instanceof ServerPlayer player) {


            if (MeditationHandler.isMeditating(player)) {


                player.setDeltaMovement(
                        Vec3.ZERO
                );


                ci.cancel();

            }
        }
    }



    /**
     * Блок прыжка
     */
    @Inject(
            method = "jumpFromGround",
            at = @At("HEAD"),
            cancellable = true
    )
    private void stopJump(
            CallbackInfo ci
    ) {


        LivingEntity entity =
                (LivingEntity)(Object)this;


        if (entity instanceof ServerPlayer player) {


            if (MeditationHandler.isMeditating(player)) {

                ci.cancel();

            }
        }
    }
}