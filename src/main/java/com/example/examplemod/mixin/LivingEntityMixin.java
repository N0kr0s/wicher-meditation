package com.example.examplemod.mixin;

import com.example.examplemod.MeditationManager;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {

    @Inject(method = "getPose", at = @At("HEAD"), cancellable = true)
    private void forceMeditationPose(CallbackInfoReturnable<Pose> cir) {

        LivingEntity self = (LivingEntity)(Object)this;

        if (MeditationManager.MEDITATING.contains(self.getUUID())) {
            cir.setReturnValue(Pose.STANDING);
        }
    }
}