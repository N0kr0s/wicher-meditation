package com.nokros.wichermeditation.mixin;


import com.nokros.wichermeditation.client.MeditationClientState;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;


@Mixin(LivingEntityRenderer.class)
public class LivingEntityRendererMixin {


    @Redirect(
            method = "setupRotations",
            at = @At(
                    value = "INVOKE",
                    target =
                            "Lnet/minecraft/world/entity/LivingEntity;hasPose(Lnet/minecraft/world/entity/Pose;)Z"
            )
    )
    private boolean wichermeditation$changeSleepPose(
            LivingEntity entity,
            Pose pose
    ) {


        if (
                pose == Pose.SLEEPING
                        &&
                        entity == Minecraft.getInstance().player
                        &&
                        MeditationClientState.isMeditating()
        ) {

            return false;

        }


        return entity.hasPose(pose);

    }

}